package me.davidetw.controlx.common.proxy.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import me.davidetw.controlx.common.formatter.ControlXDateFormatter;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import org.intellij.lang.annotations.Language;

import java.sql.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

public final class MySQLDatabase extends SQLDatabase {

    private HikariDataSource dataSource; // TODO: Dividre con provider?

    private final @Language("SQL")
    String PLAYER_TABLE =
            "CREATE TABLE IF NOT EXISTS controlx_player" +
            "(" +
            "    id                  INT                                     AUTO_INCREMENT," +
            "    name                VARCHAR(30)                        UNIQUE KEY NOT NULL," +
            "" +
            "    PRIMARY KEY (id)" +
            ");";

    private final @Language("SQL")
    String CONTROL_TABLE =
            "CREATE TABLE IF NOT EXISTS controlx_control" +
            "(" +
            "    id                  INT                                     AUTO_INCREMENT," +
            "    staffer             INT                                           NOT NULL," +
            "    hacker              INT                                           NOT NULL," +
            "    startdate           DATETIME                                      NOT NULL," +
            "    enddate             DATETIME                                      NOT NULL," +
            "" +
            "    PRIMARY KEY (id)," +
            "" +
            "    CONSTRAINT controls_staffer_fk" +
            "        FOREIGN KEY (staffer)" +
            "        REFERENCES controlx_player (id)" +
            "        ON UPDATE CASCADE," +

            "    CONSTRAINT controls_hacker_fk" +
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
            "SELECT control.startdate, " +
            "control.enddate, " +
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
            "INSERT IGNORE INTO controlx_player (name) VALUES (?)";

    private final @Language("SQL")
    String INSERT_CONTROL =
            "INSERT INTO controlx_control (staffer, hacker, startdate, enddate)" +
            "VALUES(" +
            "       (SELECT id FROM controlx_player WHERE name = ?)," +
            "       (SELECT id FROM controlx_player WHERE name = ?)," +
            "       ?, ?)";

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

        Properties properties = getProperties();
        HikariConfig config = new HikariConfig(properties);

        config.setPoolName("ControlX");
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        config.addDataSourceProperty("allowMultiQueries", true);
        config.setMaximumPoolSize(5);

        dataSource = new HikariDataSource(config);

        logger.info("Started Hikari!");
    }

    private Properties getProperties() {
        Properties properties = new Properties();

        String host = ProxyConfig.MYSQL_HOST.getValue();
        String user = ProxyConfig.MYSQL_USERNAME.getValue();
        String password = ProxyConfig.MYSQL_PASSWORD.getValue();
        String database = ProxyConfig.MYSQL_DATABASE.getValue();
        String port = String.valueOf(ProxyConfig.MYSQL_PORT.getValue());

        properties.setProperty("driverClassName", "org.mariadb.jdbc.Driver");
        properties.setProperty("jdbcUrl", String.format("jdbc:mysql://%s:%s/%s", host, port, database));
        properties.setProperty("dataSource.serverName", host);
        properties.setProperty("dataSource.user", user);
        properties.setProperty("dataSource.password", password);
        properties.setProperty("dataSource.databaseName", database);
        properties.setProperty("dataSource.portNumber", String.valueOf(port));

        return properties;
    }

    private void createTables() {
        CompletableFuture.runAsync(() -> {
            try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {

                statement.addBatch(PLAYER_TABLE);
                statement.addBatch(CONTROL_TABLE);

                statement.executeBatch();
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
    public CompletableFuture<Integer> saveControl(SavedControl control, boolean saveStaffer, boolean saveHacker) {
        String stafferName = control.getStafferName();
        String playerName = control.getPlayerName();

        String startDate = ControlXDateFormatter.convertToDBDate(control.getStartDate());
        String endDate =  ControlXDateFormatter.convertToDBDate(control.getEndDate());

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
                controlStatement.setString(3, startDate);
                controlStatement.setString(4, endDate);
                controlStatement.execute();

                ResultSet resultSet = controlStatement.getGeneratedKeys();

                if (resultSet.next()) return resultSet.getInt("insert_id");
            } catch (SQLException e) {
                bootstrap.sendException("Error while inserting control: ", e);
            }

            return -1;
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
                    String startDate = resultSet.getString("startdate").replace(".0", "");
                    String endDate = resultSet.getString("enddate").replace(".0", "");

                    startDate = ControlXDateFormatter.convertToControlsDate(startDate);
                    endDate = ControlXDateFormatter.convertToControlsDate(endDate);

                    return Optional.of(new SavedControl(stafferName, hackerName, startDate, endDate));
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
    protected Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void disable() {
        dataSource.close();
    }

}
