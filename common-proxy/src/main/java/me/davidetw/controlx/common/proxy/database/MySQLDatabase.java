package me.davidetw.controlx.common.proxy.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import org.intellij.lang.annotations.Language;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

public final class MySQLDatabase extends SQLDatabase {

    private final ControlXBootstrap bootstrap;
    private DataSource dataSource; // TODO: Dividre con provider?

    private final @Language("SQL")
    String PLAYER_TABLE =
            "CREATE TABLE IF NOT EXISTS controlx_player" +
            "(" +
            "    id                  INT                                     AUTO_INCREMENT," +
            "    name                VARCHAR(30)                                   NOT NULL" +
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
    String GET_CONTROL =
            "SELECT *, " +
            "staffer.name AS staffer, " +
            "hacker.name AS hacker" +
            "FROM controlx_control " +
            "JOIN controlx_player AS staffer"  +
            "   ON controlx_control.staffer = controlx_player.id " +
            "JOIN controlx_player AS hacker " +
            "   ON controlx_control.hacker = controlx_player.id " +
            "WHERE id = ?;";

    private final @Language("SQL")
    String GET_STAFFERS_TOP =
            "";

    public MySQLDatabase(ControlXBootstrap bootstrap) {
        this.bootstrap = bootstrap;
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
    public void saveControl(SavedControl control) {
        CompletableFuture.runAsync(() -> {

        });
    }

    @Override
    public CompletableFuture<Optional<SavedControl>> getControlFromId(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection connection = getConnection(); PreparedStatement statement = connection.prepareStatement(GET_CONTROL)) {

                ResultSet resultSet = statement.executeQuery();
                if (resultSet.next()) {
                    String stafferName = resultSet.getString("staffer");
                    String hackerName = resultSet.getString("hacker");
                    String startDate = resultSet.getTimestamp("startdate").toString();
                    String endDate = resultSet.getTimestamp("enddate").toString();

                    return Optional.of(new SavedControl(stafferName, hackerName, startDate, endDate));
                }

            } catch (SQLException e) {
                bootstrap.sendException("Error while getting control from database: ", e);
            }

            return Optional.empty();
        });
    }

    @Override
    public CompletableFuture<Map<String, Integer>> getStaffersTop() {
        return null;
    }

    @Override
    protected Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

}
