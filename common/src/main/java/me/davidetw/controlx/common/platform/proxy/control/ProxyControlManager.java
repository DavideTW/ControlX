package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.control.impl.BaseControlManager;
import me.davidetw.controlx.common.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.objects.SavedControl;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProxyControlManager extends BaseControlManager {

    private final ProxyControlXBootstrap boostrap;
    private final ControlXSenderFactory<?> senderFactory;
    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere
    private final Map<String, List<Integer>> stafferControls;

    // Due mappe (String, List<Integer>), una per staffer e una per hacker

    // Inserire nello storage del controllo il server dell'hacker originario

    // Salvare su file ogni hacker e controlli forse è troppo???
    // Salvare solo staffer e il loro int del controlllo?
    // E cosi come cazzo fai se uno vuole sapere i controlli di un hacker?

    public ProxyControlManager(ProxyControlXPlugin plugin) {
        this.boostrap = plugin.getBoostrap();
        this.senderFactory = plugin.getSenderFactory();

        this.savedControls = new HashMap<>();
        this.stafferControls = new HashMap<>();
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

    private Map<String, Integer> getStaffersTop() {
        Map<String, Integer> staffersTop = new HashMap<>();

        int nTop = Math.min(10, stafferControls.size());
        if (nTop == 0) {
            return staffersTop;
        }

        for (int i = 0; i < nTop; i++) {

        }

        return staffersTop;
    }

}
