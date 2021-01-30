package me.davidetw.controlx.bungee;

import com.zaxxer.hikari.HikariDataSource;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.object.ControlDB;
import me.davidetw.controlx.bungee.utils.object.ControlTop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MySQL {

    private HikariDataSource hikari;

    public void dataSource() {
        String address = Language.SQLHOST;
        String name = Language.SQLDATABASE;
        String username = Language.SQLUSERNAME;
        String password = Language.SQLPASSWORD;
        int port = Language.SQLPORT;
        hikari = new HikariDataSource();
        String jdbc = "jdbc:mysql://{address}:{port}/{db}";
        jdbc = jdbc.replace("{address}", address);
        jdbc = jdbc.replace("{port}", String.valueOf(port));
        jdbc = jdbc.replace("{db}", name);
        hikari.setJdbcUrl(jdbc);
        hikari.setUsername(username);
        hikari.setPassword(password);
        hikari.addDataSourceProperty("autoReconnect", true);
        hikari.addDataSourceProperty("cachePrepStmts", true);
        hikari.addDataSourceProperty("prepStmtCacheSize", 250);
        hikari.addDataSourceProperty("prepStmtCacheSqlLimit", 2048);
        hikari.addDataSourceProperty("useServerPrepStmts", true);
        hikari.addDataSourceProperty("cacheResultSetMetadata", true);
        hikari.setMaximumPoolSize(16);
        hikari.setConnectionTimeout(30000);
    }

    public void createTable() {
        if (Language.SAVE_CONTROL){
            try {
                Connection connection = hikari.getConnection();
                PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS ControlX_History (id INT, name VARCHAR(30), staffer VARCHAR (30), duration VARCHAR(10), startDate VARCHAR(20), endDate VARCHAR(20));");
                statement.executeUpdate();
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if(Language.CONTROL_STAFFER_COUNT){
            try {
                Connection connection = hikari.getConnection();
                PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS ControlX_Top (name VARCHAR(30), value INT);");
                statement.executeUpdate();
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void addValueTop(String name){
        try {
            Connection connection = hikari.getConnection();
            if (isPresent("ControlX_Top", name)) {
                int controlli = getControlliStaffer(name);
                controlli++;
                PreparedStatement statement = connection.prepareStatement("UPDATE ControlX_Top SET value='" + controlli + "' WHERE name='" + name + "';");
                statement.executeUpdate();
            }else{
                PreparedStatement statement = connection.prepareStatement("INSERT INTO ControlX_Top (name, value) VALUES ('" + name + "', '1');");
                statement.executeUpdate();
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addControllo(int id, String name, String staffer, String duration, String startDate, String endDate) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("INSERT INTO ControlX_History (id, name, staffer, duration, startDate, endDate) VALUES ('" + id + "', '" + name + "', '" + staffer + "', '" + duration + "', '" + startDate + "', '" + endDate + "');");
            statement.executeUpdate();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ControlDB getControllo(String name,int id){
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM ControlX_History WHERE name LIKE '" + name + "' AND id='" + id + "';");
            ResultSet result = statement.executeQuery();
            String hacker = "";
            String dateLast = "";
            String dateFirst = "";
            while(result.next()){
                hacker = result.getString("name");
                dateLast = result.getString("endDate");
            }
            PreparedStatement statement2 = connection.prepareStatement("SELECT * FROM ControlX_History WHERE name LIKE '" + name + "' AND id='1';");
            ResultSet result2 = statement2.executeQuery();
            while(result2.next()){
                dateFirst = result.getString("endDate");
            }
            connection.close();
            return new ControlDB(hacker,dateLast,dateFirst,"");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ControlDB getControlloInspect(String name,int id){
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM ControlX_History WHERE name LIKE '" + name + "' AND id='" + id + "';");
            ResultSet result = statement.executeQuery();
            String hacker = "";
            String dateLast = "";
            String dateFirst = "";
            String staffer = "";
            while(result.next()){
                hacker = result.getString("name");
                dateLast = result.getString("endDate");
                dateFirst = result.getString("startDate");
                staffer = result.getString("staffer");
            }
            connection.close();
            return new ControlDB(hacker,dateLast,dateFirst,staffer);
        } catch (SQLException e) {
            e.printStackTrace();
        }
            return null;
    }

    public void getUsers(List<String> list){
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT DISTINCT name FROM ControlX_History;");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                list.add(result.getString("name"));
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getTop(List<ControlTop> list) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM ControlX_Top ORDER BY value DESC LIMIT 10;");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                list.add(new ControlTop(result.getString("name"),result.getInt("value")));
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getTopTab(List<String> list) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM ControlX_Top;");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                list.add(result.getString("name"));
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getControlliStaffer(String value) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM ControlX_Top WHERE name='" + value + "';");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                return result.getInt("value");
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void resetValue(String name,String table) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("DELETE FROM " + table + " WHERE name='" + name + "';");
            statement.executeUpdate();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateValue(String name, int value, String table) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("UPDATE " + table + " SET value='" + value + "' WHERE name='" + name + "';");
            statement.executeUpdate();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void clearTable(String table) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("DELETE FROM " + table + ";");
            statement.executeUpdate();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean hasNoValue(String name, String table) {
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + table + " WHERE name='" + name + "';");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                return result.getInt("value") == 0;
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isPresent(String table, String value) {
        try {
            boolean rtn = false;
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + table + " WHERE name LIKE '" + value + "';");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                rtn = true;
            }
            connection.close();
            return rtn;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getLastIdWithName(String table, String name) {
        int id = 0;
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + table + " WHERE name LIKE '" + name + "';");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                id = result.getInt("id");
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }

    public boolean isEmpty(String table){
        try {
            Connection connection = hikari.getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM " + table + ";");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                return false;
            }
            connection.close();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true;
    }
}
