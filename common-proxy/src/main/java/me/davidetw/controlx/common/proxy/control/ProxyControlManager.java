package me.davidetw.controlx.common.proxy.control;

import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import me.davidetw.controlx.common.control.BaseControlManager;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public final class ProxyControlManager extends BaseControlManager {

    private final ProxyControlXBootstrap boostrap;
    private final ControlXSenderFactory<?> senderFactory;

    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere
    private final Map<String, List<Integer>> stafferControls;
    private final Map<String, List<Integer>> hackerControls;

    // Inserire nello storage del controllo il server dell'hacker originario

    public ProxyControlManager(ProxyControlXPlugin plugin) {
        this.boostrap = plugin.getBoostrap();
        this.senderFactory = plugin.getSenderFactory();

        this.savedControls = new HashMap<>();
        this.stafferControls = new TreeMap<>();
        this.hackerControls = new HashMap<>();
    }

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        LocalDateTime now = LocalDateTime.now();
        String time = timeFormatter.format(now);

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
            // TODO: Idea. Aggiungere il controllo alla mappa dei savedControl e poi dalla task salvare in base al metodo di saving impostato

        }

        return -1;
    }

    public void handleDisconnect(String hackerName) {
        getControlFromPlayer(hackerName).ifPresent(control -> {

            ControlXPlayerInfo staffer = control.getStafferInfo();
            String stafferName = staffer.getPlayerName();

            senderFactory.wrap(stafferName).ifPresent(sender -> {
                        boostrap.sendPlayerToServer(stafferName, staffer.getPlayerServer());

                        sender.sendMessage(ProxyLanguage.PLAYER_SLOGGED.getValue()
                                .replace("%hacker%", hackerName));
                    }
            );

            ProxyConfig.CONTROL_DISCONNECT_COMMANDS.getValue().forEach(command ->
                    boostrap.executeCommand(command
                            .replace("%hacker%", hackerName))
            );

            // TODO: capire come risolvere problema del ban sulla gui e ban allo slog...
            // TODO: Non bisogna liberare la location su bukkit???

            finishCurrentControl(control);
        });
    }

    public List<Integer> getStafferControls(String stafferName) { // TODO: Capire lower case ecc ecc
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

    public CompletableFuture<Map<String, Integer>> getStaffersTop() {
        // TODO: Get from db abstract
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Integer> map = new LinkedHashMap<>();

            map.put("DavideTW", 5);
            map.put("ABC", 5);
            map.put("AlessioTW", 3);

            return map;
        });
    }

}
