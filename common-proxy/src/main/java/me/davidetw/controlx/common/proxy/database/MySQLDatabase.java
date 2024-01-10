package me.davidetw.controlx.common.proxy.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import org.intellij.lang.annotations.Language;

import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class MySQLDatabase extends SQLDatabase {

    private HikariDataSource dataSource; // TODO: Update: Dividre con provider?

    private final @Language("SQL")
    String PLAYER_TABLE =
            "CREATE TABLE IF NOT EXISTS controlx_player" +
            "(" +
            "    id                  INTEGER PRIMARY KEY                                     AUTOINCREMENT," +
            "    name                VARCHAR(30)                        UNIQUE NOT NULL" +
            ");";

    private final @Language("SQL")
    String CONTROL_TABLE =
            "CREATE TABLE IF NOT EXISTS controlx_control" +
            "(" +
            "    id                  INTEGER PRIMARY KEY                    AUTOINCREMENT," +
            "    staffer             INT                                            NOT NULL," +
            "    hacker              INT                                            NOT NULL," +
            "    start_date          BIGINT                                         NOT NULL," +
            "    end_date            BIGINT                                         NOT NULL," +
            "" +
            "        FOREIGN KEY (staffer)" +
            "        REFERENCES controlx_player (id)" +
            "        ON UPDATE CASCADE," +
            "" +
            "        FOREIGN KEY (hacker)" +
            "        REFERENCES controlx_player (id)" +
            "        ON UPDATE CASCADE" +
            ");";

    private final @Language("SQL")
    String GET_STAFFERS =
            "SELECT name, control.id " +
            "FROM controlx_control AS control " +
            "JOIN controlx_player AS staffer " +
            "   ON control.staffer = staffer.id;";

    private final @Language("SQL")
    String GET_HACKERS =
            "SELECT name, control.id " +
            "FROM controlx_control AS control " +
            "JOIN controlx_player AS hacker " +
            "   ON control.hacker = hacker.id;";

    private final @Language("SQL")
    String GET_CONTROL =
            "SELECT control.start_date, " +
            "control.end_date, " +
            "staffer.name AS staffer, " +
            "hacker.name AS hacker " +
            "FROM controlx_control as control " +
            "JOIN controlx_player AS staffer" +
            "   ON control.staffer = staffer.id " +
            "JOIN controlx_player AS hacker " +
            "   ON control.hacker = hacker.id " +
            "WHERE control.id = ? ";

    private final @Language("SQL")
    String GET_STAFFERS_TOP =
            "SELECT staffer.name as staffer, " +
            "COUNT(*) AS count " +
            "FROM controlx_control " +
            "JOIN controlx_player AS staffer " +
            "   ON controlx_control.staffer = staffer.id " +
            "GROUP BY staffer.id " +
            "ORDER BY count DESC " +
            "LIMIT 10;";

    private final @Language("SQL")
    String INSERT_PLAYER =
            "INSERT OR IGNORE INTO controlx_player (name) VALUES (?)";

    private final @Language("SQL")
    String INSERT_CONTROL =
            "INSERT INTO controlx_control (staffer, hacker, start_date, end_date)" +
            "VALUES(" +
            "       (SELECT id FROM controlx_player WHERE name = ?)," +
            "       (SELECT id FROM controlx_player WHERE name = ?)," +
            "       ?, ?)";

    // Migration

    private final @Language("SQL")
    String OLD_TABLE_EXIST = "SELECT * FROM information_schema.tables WHERE table_schema = ? AND table_name = 'ControlX_History' LIMIT 1;";

    private final @Language("SQL")
    String MIGRATE_PLAYERS = "INSERT INTO controlx_player (name)" +
                             "SELECT DISTINCT name FROM ControlX_History WHERE name NOT IN (SELECT name FROM controlx_player);";

    private final @Language("SQL")
    String MIGRATE_STAFFERS = "INSERT INTO controlx_player (name)" +
                              "SELECT DISTINCT staffer FROM ControlX_History WHERE staffer NOT IN (SELECT name FROM controlx_player);";

    private final @Language("SQL")
    String MIGRATE_CONTROLS = "INSERT INTO controlx_control (staffer, hacker, start_date, end_date)" +
                              "SELECT" +
                              "    (SELECT id FROM controlx_player WHERE name = old.staffer)," +
                              "    (SELECT id FROM controlx_player WHERE name = old.name)," +
                              "    UNIX_TIMESTAMP(STR_TO_DATE(CONCAT(old.startDate, \":00\"), \"%d-%m-%Y %T\")) * 1000," +
                              "    UNIX_TIMESTAMP(STR_TO_DATE(CONCAT(old.endDate, \":00\"), \"%d-%m-%Y %T\")) * 1000 " +
                              "FROM ControlX_History as old";

    private final @Language("SQL")
    String DELETE_OLD_TABLES = "DROP TABLE ControlX_History; DROP TABLE ControlX_Top";

    public MySQLDatabase(ControlXBootstrap bootstrap) {
        super(bootstrap);
    }

    @Override
    public void init() {
        initHikari();
        createTables();
    }

    private void initHikari() {
        Logger logger = bootstrap.getLogger();
        logger.info("Starting Hikari...");

        HikariConfig config = new HikariConfig();

        if (ProxyConfig.DATABASE_TYPE.getValue().equals("MySQL")) {
            String host = ProxyConfig.MYSQL_HOST.getValue();
            String user = ProxyConfig.MYSQL_USERNAME.getValue();
            String password = ProxyConfig.MYSQL_PASSWORD.getValue();
            String database = ProxyConfig.MYSQL_DATABASE.getValue();
            String port = String.valueOf(ProxyConfig.MYSQL_PORT.getValue());

            config.addDataSourceProperty("cachePrepStmts", "true");
            config.addDataSourceProperty("prepStmtCacheSize", "250");
            config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
            config.addDataSourceProperty("allowMultiQueries", true);
            config.setMaximumPoolSize(5);
            config.addDataSourceProperty("characterEncoding", "utf8");
            config.addDataSourceProperty("useUnicode","true");

            config.setPoolName("ControlX");
            config.setDriverClassName("com.mysql.cj.jdbc.Driver");
            config.setJdbcUrl(String.format("jdbc:mysql://%s:%s/%s", host, port, database));
            config.setUsername(user);
            config.setPassword(password);
        } else {
            File file = new File(bootstrap.getBaseFolder(), "database.db");

            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    bootstrap.getLogger().log(Level.SEVERE, "Failed to create database file", e);
                    return;
                }
            }

            config.setJdbcUrl("jdbc:sqlite:" + file.getAbsolutePath());
            config.setDriverClassName("org.sqlite.JDBC");
        }

        dataSource = new HikariDataSource(config);

        logger.info("Started Hikari!");
    }

    private void createTables() {
        CompletableFuture.runAsync(() -> {
            try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {

                statement.execute(PLAYER_TABLE);
                statement.execute(CONTROL_TABLE);

            } catch (SQLException e) {
                bootstrap.sendException("Error while creating tables: ", e);
            }
        });
    }

    @Override
    public CompletableFuture<Map<String, List<Integer>>> getStaffers() {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, List<Integer>> staffers = new HashMap<>();

            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(GET_STAFFERS)) {

                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()) {
                    String stafferName = resultSet.getString("name");
                    int controlId = resultSet.getInt("id");

                    List<Integer> ids = staffers.getOrDefault(stafferName, new ArrayList<>());
                    ids.add(controlId);

                    staffers.putIfAbsent(stafferName, ids);
                }

            } catch (SQLException e) {
                bootstrap.sendException("Error while getting staffers from database: ", e);
            }

            return staffers;
        });
    }

    @Override
    public CompletableFuture<Map<String, List<Integer>>> getHackers() {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, List<Integer>> hackers = new HashMap<>();

            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(GET_HACKERS)) {

                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()) {
                    String hackerName = resultSet.getString("name");
                    int controlId = resultSet.getInt("id");

                    List<Integer> ids = hackers.getOrDefault(hackerName, new ArrayList<>());
                    ids.add(controlId);

                    hackers.putIfAbsent(hackerName, ids);
                }

            } catch (SQLException e) {
                bootstrap.sendException("Error while getting hackers from database: ", e);
            }

            return hackers;
        });
    }

    @Override
    public CompletableFuture<Optional<Integer>> saveControl(SavedControl control, boolean saveStaffer, boolean saveHacker) {
        String stafferName = control.getStafferName();
        String playerName = control.getPlayerName();

        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection();
                 PreparedStatement playerStatement = connection.prepareStatement(INSERT_PLAYER);
                 PreparedStatement controlStatement = connection.prepareStatement(INSERT_CONTROL, Statement.RETURN_GENERATED_KEYS)) {

                if (saveStaffer) {
                    playerStatement.setString(1, stafferName);
                    playerStatement.addBatch();
                }

                if (saveHacker) {
                    playerStatement.setString(1, playerName);
                    playerStatement.addBatch();
                }

                if (saveHacker || saveStaffer) playerStatement.executeBatch();

                controlStatement.setString(1, stafferName);
                controlStatement.setString(2, playerName);
                controlStatement.setLong(3, control.getStartDate());
                controlStatement.setLong(4, control.getEndDate());
                controlStatement.execute();

                ResultSet resultSet = controlStatement.getGeneratedKeys();

                if (resultSet.next()) return Optional.of(resultSet.getInt(1));
            } catch (SQLException e) {
                bootstrap.sendException("Error while inserting control: ", e);
            }

            return Optional.empty();
        });
    }

    @Override
    public CompletableFuture<Optional<SavedControl>> getControlFromId(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(GET_CONTROL)) {

                statement.setInt(1, id);

                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    String stafferName = resultSet.getString("staffer");
                    String hackerName = resultSet.getString("hacker");
                    long startDate = resultSet.getLong("start_date");
                    long endDate = resultSet.getLong("end_date");

                    return Optional.of(new SavedControl(
                            stafferName,
                            hackerName,
                            startDate,
                            endDate
                    ));
                }

            } catch (SQLException e) {
                bootstrap.sendException(String.format("Error while getting control #%s from database: ", id), e);
            }

            return Optional.empty();
        });
    }

    @Override
    public CompletableFuture<Map<String, Integer>> getStaffersTop() {
        return CompletableFuture.supplyAsync(() -> {

            Map<String, Integer> top = new LinkedHashMap<>();

            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(GET_STAFFERS_TOP)) {

                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()) {
                    String stafferName = resultSet.getString("staffer");
                    int count = resultSet.getInt("count");

                    top.put(stafferName, count);
                }

            } catch (SQLException e) {
                bootstrap.sendException("Error while getting staffers top from database: ", e);
            }

            return top;
        });
    }

    @Override
    public CompletableFuture<Boolean> doesOldTableExist() {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(OLD_TABLE_EXIST)) {

                statement.setString(1, ProxyConfig.MYSQL_DATABASE.getValue());

                ResultSet resultSet = statement.executeQuery();
                return resultSet.next();
            } catch (SQLException e) {
                bootstrap.sendException("Error while checking if table exists: ", e);
            }

            return false;
        });
    }

    @Override
    public CompletableFuture<Boolean> migrateToNewDB() {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {

                statement.execute(MIGRATE_PLAYERS);
                statement.execute(MIGRATE_STAFFERS);
                statement.execute(MIGRATE_CONTROLS);

                return true;

            } catch (SQLException e) {
                bootstrap.sendException("Error while migrating database: ", e);
            }

            return false;
        });
    }

    @Override
    public CompletableFuture<Boolean> deleteOldTables() {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {

                statement.execute(DELETE_OLD_TABLES);

                return true;

            } catch (SQLException e) {
                bootstrap.sendException("Error while deleting old tables: ", e);
            }

            return false;
        });
    }

    @Override
    protected Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void disable() {
        dataSource.close();
    }

}
