package me.davidetw.controlx.common.platform.bukkit.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.platform.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.sender.ControlXSender;

public class ReloadSubCommand extends AbstractControlXCommand {

    public ReloadSubCommand() {
        super("reload", "controlx.reload", "", "Reload the plugin", false);
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {



        sender.sendMessage(BukkitLanguage.RELOADED.getValue());
    }

}
