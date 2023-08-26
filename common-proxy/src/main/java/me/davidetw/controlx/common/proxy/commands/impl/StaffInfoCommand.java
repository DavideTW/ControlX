package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class StaffInfoCommand extends AbstractControlXCommand {

    private final ProxyControlManager controlManager;

    public StaffInfoCommand(ProxyControlXPlugin plugin) {
        super("staffinfo", "staffinfo", "", "Show information about controls of a staffer", false);
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String stafferName = args[1];
        List<Integer> controls = controlManager.getStafferControls(stafferName);

        ProxyLanguage.INFO_STAFFER_CONTROL.getValue()
                .forEach(message -> sender.sendMessage(message
                        .replace("%name%", stafferName)
                        .replace("%num%", String.valueOf(controls.size()))));
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(
                new LiteralCommandArgument(
                        true,
                        controlManager.getStaffers(),
                        (sender, arg) -> sender.sendMessage(ProxyLanguage.PLAYER_NOT_FOUND.getValue().replace("%name%", arg))
                )
        );
    }

}
