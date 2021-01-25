package me.davidetw.controlx.bungee.utils;

import java.sql.*;

public class MySQL {

    private Connection connection;
    private String host;
    private String database;
    private String username;
    private String password;
    private int port;

    public void createTable(){
        try {
            openConnection();
            PreparedStatement st = connection.prepareStatement("CREATE TABLE IF NOT EXISTS table (ram_used VARCHAR(225));");
            st.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void openConnection() throws SQLException{
        if (connection != null && !connection.isClosed()){
            connection.close();
        }

        synchronized (this){
            try {
                if (connection != null && !connection.isClosed()){
                    connection.close();
                }
                Class.forName("com.mysql.jdbc.Driver");
                connection = DriverManager.getConnection("jdbc:mysql://" + this.host + ":" + this.port + "/" + this.database, this.username, this.password);
            } catch (SQLException | ClassNotFoundException throwables) {
                throwables.printStackTrace();
            }
        }
    }
}
