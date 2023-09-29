package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.Map;

public final class TopSubCommand extends AbstractControlXCommand {

    private final ProxyControlManager controlManager;

    public TopSubCommand(ProxyControlXPlugin plugin) {
        super(
                "top",
                ControlXProxyPermission.COMMAND_TOP,
                "",
                "Show the top staffers of controls",
                false
        );
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        // TODO: Cache for top, sort the stafferControls?

        controlManager.getStaffersTop().thenAccept(map -> {
            if (map.isEmpty()) {
                sender.sendMessage(ProxyLanguage.TOP_EMPTY.getValue());
                return;
            }

            ProxyLanguage.TOP_HEADER.getValue().forEach(sender::sendMessage);

            int pos = 1;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String staffer = entry.getKey();
                int value = entry.getValue();

                sender.sendMessage(ProxyLanguage.TOP_STAFFER.getValue()
                        .replace("%pos%", String.valueOf(pos))
                        .replace("%staffer%", staffer)
                        .replace("%amount%", String.valueOf(value))
                );
                pos++;
            }

            ProxyLanguage.TOP_FOOTER.getValue().forEach(sender::sendMessage);
        });
    }

}
