package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class ReloadSubCommand extends AbstractControlXCommand {

    private final FileManager fileManager;

    public ReloadSubCommand(ProxyControlXPlugin plugin) {
        super(
                "reload",
                ControlXProxyPermission.COMMAND_RELOAD,
                "",
                "Reload the plugin",
                false);

        this.fileManager = plugin.getFileManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        fileManager.load();

        sender.sendMessage(ProxyLanguage.RELOADED.getValue());
    }

}
