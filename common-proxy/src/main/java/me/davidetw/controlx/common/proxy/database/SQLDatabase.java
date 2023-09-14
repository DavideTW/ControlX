package me.davidetw.controlx.common.proxy.database;

import me.davidetw.controlx.common.proxy.control.model.SavedControl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public abstract class SQLDatabase {

    public SQLDatabase() {
        init();
    }

    public abstract void init();

    public abstract void saveControl(SavedControl control);

    public abstract CompletableFuture<Optional<SavedControl>> getControlFromId(int id);

    public abstract CompletableFuture<Map<String, Integer>> getStaffersTop();

    protected abstract Connection getConnection() throws SQLException;

}
