package me.davidetw.controlx.bungee;

import me.davidetw.controlx.bungee.file.Language;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySQL {

    private final ControlXBungee instance;
    private Connection connection;

    public MySQL(ControlXBungee instance) {
        this.instance = instance;
    }

    public void createTable() {
        if (Language.SAVE_CONTROL){
            try {
                PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS ControlX_History (id INT, name VARCHAR(30), staffer VARCHAR (30), duration VARCHAR(10), startDate VARCHAR(20), endDate VARCHAR(20));");
                statement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if(Language.CONTROL_STAFFER_COUNT){
            try {
                PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS ControlX_Top (name VARCHAR(30), value INT);");
                statement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
