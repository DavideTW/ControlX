package me.davidetw.controlx.common.proxy.database;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public abstract class SQLDatabase {

    protected final ControlXBootstrap bootstrap;

    public SQLDatabase(ControlXBootstrap bootstrap) {
        this.bootstrap = bootstrap;
        init();
    }

    public abstract void init();

    public abstract CompletableFuture<Map<String, List<Integer>>> getStaffers();

    public abstract CompletableFuture<Map<String, List<Integer>>> getHackers();

    public abstract CompletableFuture<Optional<Integer>> saveControl(SavedControl control, boolean saveStaffer, boolean saveHacker);

    public abstract CompletableFuture<Optional<SavedControl>> getControlFromId(int id);

    public abstract CompletableFuture<Map<String, Integer>> getStaffersTop();

    public abstract CompletableFuture<Boolean> doesOldTableExist();

    public abstract CompletableFuture<Boolean> migrateToNewDB();

    public abstract CompletableFuture<Boolean> deleteOldTables();

    protected abstract Connection getConnection() throws SQLException;

    public abstract void disable();

}
