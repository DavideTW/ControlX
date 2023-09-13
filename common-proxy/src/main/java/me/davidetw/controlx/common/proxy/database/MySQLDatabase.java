package me.davidetw.controlx.common.proxy.database;

import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import org.intellij.lang.annotations.Language;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public final class MySQLDatabase extends SQLDatabase {

    private static final @Language("SQL")
    String HOUSE_TABLE = """
            CREATE TABLE IF NOT EXISTS controlx_controls
            (
                id                  INT                                                  ,

                PRIMARY KEY (id)
            );
            """;

    @Override
    public void init() {
        initHikari();
        createTables();
    }

    private void createTables() {
        CompletableFuture.runAsync(() -> {
            try (Connection connection = getConnection();
                 PreparedStatement statement = connection.prepareStatement(HOUSE_TABLE)) {

                statement.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void initHikari() {

    }

    @Override
    public void saveControl(SavedControl control) {
        CompletableFuture.runAsync(() -> {

        });
    }

    @Override
    public CompletableFuture<Optional<SavedControl>> getControlFromId(int id) {
        return null;
    }

    @Override
    public CompletableFuture<Map<String, Integer>> getStaffersTop() {
        return null;
    }

    @Override
    protected Connection getConnection() {
        return null;
    }

}
