package me.davidetw.controlx.common.proxy.control;

import me.davidetw.controlx.common.control.BaseControlManager;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import me.davidetw.controlx.common.proxy.database.SQLDatabase;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public final class ProxyControlManager extends BaseControlManager {

    private final ControlXPlugin plugin;
    private final ProxyControlXBootstrap boostrap;
    private final SQLDatabase database;

    private final Map<Integer, SavedControl> savedControls;
    private final Map<String, List<Integer>> stafferControls;
    private final Map<String, List<Integer>> hackerControls;

    public ProxyControlManager(ProxyControlXPlugin plugin) {
        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();
        this.database = plugin.getDatabase();

        this.savedControls = new HashMap<>();
        this.stafferControls = new HashMap<>();
        this.hackerControls = new HashMap<>();
    }

    public void load() {
        plugin.getScheduler().later(() -> {
            database.getStaffers().thenAccept(stafferControls::putAll);
            database.getHackers().thenAccept(hackerControls::putAll);
        }, 1, TimeUnit.SECONDS);
    }

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        Optional<String> stafferServerName = boostrap.getPlayerServerName(stafferName);
        Optional<String> playerServerName = boostrap.getPlayerServerName(playerName);

        if (stafferServerName.isEmpty() || playerServerName.isEmpty()) return;

        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName, stafferServerName.get()),
                        new ControlXPlayerInfo(playerName, playerServerName.get())
                )
        );
    }

    @Override
    public CompletableFuture<Void> finishCurrentControl(CurrentControl control) {
        removeCurrentControl(control);

        if (ProxyConfig.SAVE_CONTROL_INFO.getValue()) {
            SavedControl savedControl = SavedControl.createFromCurrentControl(control);

            return saveControl(savedControl, true).thenApply(bool -> null);
        }

        return CompletableFuture.completedFuture(null);
    }

    public CompletableFuture<Boolean> saveControl(SavedControl savedControl, boolean cache) {
        String stafferName = savedControl.getStafferName();
        String hackerName = savedControl.getPlayerName();

        boolean saveStaffer = getStafferControls(stafferName).isEmpty();
        boolean saveHacker = getPlayerControls(hackerName).isEmpty();

        return database.saveControl(savedControl, saveStaffer, saveHacker).thenApply(optionalId -> {
            if (optionalId.isEmpty()) return false;

            int id = optionalId.get();

            if (cache) {
                cacheSavedControl(id, savedControl);
            }

            addStafferControl(stafferName, id);
            addHackerControl(hackerName, id);
            return true;
        });
    }

    private void cacheSavedControl(int key, SavedControl control) {
        savedControls.put(key, control);

        plugin.getScheduler().laterAsync(() -> savedControls.remove(key), 5, TimeUnit.MINUTES);
    }

    private void addStafferControl(String stafferName, int id) {
        List<Integer> controls = getStafferControls(stafferName);

        controls.add(id);
        stafferControls.putIfAbsent(stafferName, controls);
    }

    private void addHackerControl(String hackerName, int id) {
        List<Integer> controls = getPlayerControls(hackerName);

        controls.add(id);
        hackerControls.putIfAbsent(hackerName, controls);
    }

    public void handleDisconnect(String hackerName) {
        getControlFromPlayer(hackerName).ifPresent(control -> {

            ControlXPlayerInfo staffer = control.getStafferInfo();
            String stafferName = staffer.getPlayerName();

            plugin.getSenderFactory().wrap(stafferName).ifPresent(sender -> {
                boostrap.sendPlayerToServer(stafferName, staffer.getPlayerServer());
                sender.sendMessage(ProxyLanguage.PLAYER_SLOGGED.getValue().replace("%hacker%", hackerName));
            });

            ProxyConfig.CONTROL_DISCONNECT_COMMANDS.getValue().forEach(command ->
                    boostrap.executeConsoleCommand(command.replace("%hacker%", hackerName))
            );

            finishCurrentControl(control);
        });
    }

    public void handleCommandAction(String hackerName, String command) {
        getControlFromPlayer(hackerName)
                .ifPresent(control -> finishCurrentControl(control)
                        .thenAccept(voidd -> boostrap.executeConsoleCommand(command)));
    }

    public CompletableFuture<Optional<SavedControl>> getSavedControl(int id) {
        if (savedControls.containsKey(id)) {
            return CompletableFuture.completedFuture(Optional.of(savedControls.get(id)));
        }

        CompletableFuture<Optional<SavedControl>> controlFuture = database.getControlFromId(id);
        controlFuture.thenAccept(savedControl -> savedControl.ifPresent(control -> cacheSavedControl(id, control)));

        return controlFuture;
    }

    public List<Integer> getStafferControls(String stafferName) {
        return stafferControls.getOrDefault(stafferName, new ArrayList<>());
    }

    public List<Integer> getPlayerControls(String playerName) {
        return hackerControls.getOrDefault(playerName, new ArrayList<>());
    }

    public List<String> getStaffers() {
        return new ArrayList<>(stafferControls.keySet());
    }

    public List<String> getPlayers() {
        return new ArrayList<>(hackerControls.keySet());
    }

    public CompletableFuture<Map<String, Integer>> getStaffersTop() { // TODO: Update: Get dal db sempre???
        return database.getStaffersTop();
    }

}
