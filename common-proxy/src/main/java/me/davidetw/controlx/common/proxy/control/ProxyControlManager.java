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
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public final class ProxyControlManager extends BaseControlManager {

    private final ControlXPlugin plugin;
    private final ProxyControlXBootstrap boostrap;
    private final SQLDatabase database;
    private final ControlXSenderFactory<?> senderFactory;

    private final Map<Integer, SavedControl> savedControls;
    private final Map<String, List<Integer>> stafferControls;
    private final Map<String, List<Integer>> hackerControls;

    public ProxyControlManager(ProxyControlXPlugin plugin) {
        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();
        this.database = plugin.getDatabase();
        this.senderFactory = plugin.getSenderFactory();

        this.savedControls = new HashMap<>();
        this.stafferControls = new HashMap<>();
        this.hackerControls = new HashMap<>();

        database.getStaffers().thenAccept(stafferControls::putAll);
        database.getHackers().thenAccept(hackerControls::putAll);
    }

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        LocalDateTime now = LocalDateTime.now();
        String time = BaseControlManager.FORMATTER.format(now);

        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName, boostrap.getPlayerServerName(playerName)),
                        new ControlXPlayerInfo(playerName, boostrap.getPlayerServerName(playerName)),
                        time
                )
        );
    }

    @Override
    public int finishCurrentControl(CurrentControl control) {
        removeCurrentControl(control);

        if (ProxyConfig.SAVE_CONTROL_INFO.getValue()) {
            LocalDateTime now = LocalDateTime.now();

            String stafferName = control.getStafferInfo().getPlayerName();
            String hackerName = control.getPlayerInfo().getPlayerName();

            SavedControl savedControl = SavedControl.createFromCurrentControl(control, BaseControlManager.FORMATTER.format(now));

            boolean saveStaffer = getStafferControls(stafferName).isEmpty();
            boolean saveHacker = getPlayerControls(hackerName).isEmpty();

            database.saveControl(savedControl, saveStaffer, saveHacker).thenAccept(id -> {
                if (id == -1) return;

                cacheSavedControl(id, savedControl);

                addStafferControl(stafferName, id);
                addHackerControl(hackerName, id);
            });
        }

        return -1;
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

            senderFactory.wrap(stafferName).ifPresent(sender -> {
                boostrap.sendPlayerToServer(stafferName, staffer.getPlayerServer());
                sender.sendMessage(ProxyLanguage.PLAYER_SLOGGED.getValue().replace("%hacker%", hackerName));
            });

            ProxyConfig.CONTROL_DISCONNECT_COMMANDS.getValue().forEach(command ->
                    boostrap.executeCommand(command.replace("%hacker%", hackerName))
            );

            // TODO: capire come risolvere problema del ban sulla gui e ban allo slog...
            // TODO: Non bisogna liberare la location su bukkit???

            finishCurrentControl(control);
        });
    }

    public CompletableFuture<Optional<SavedControl>> getSavedControl(int id) {
        if (savedControls.containsKey(id)) {
            return CompletableFuture.completedFuture(Optional.of(savedControls.get(id)));
        }

        return database.getControlFromId(id);
    }

    public List<Integer> getStafferControls(String stafferName) {
        return stafferControls.getOrDefault(stafferName, new ArrayList<>());
    }

    public List<Integer> getPlayerControls(String playerName) {
        return hackerControls.getOrDefault(playerName, new ArrayList<>());
    }

    public Set<String> getStaffers() {
        return stafferControls.keySet();
    }

    public Set<String> getPlayers() {
        return hackerControls.keySet();
    }

    public CompletableFuture<Map<String, Integer>> getStaffersTop() { // TODO: Get dal db sempre???
        return database.getStaffersTop();
    }

}
