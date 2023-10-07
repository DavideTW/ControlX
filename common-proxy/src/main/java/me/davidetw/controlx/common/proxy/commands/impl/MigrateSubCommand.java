package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class MigrateSubCommand extends AbstractControlXCommand {

    private final ProxyControlXPlugin plugin;
    private final ProxyControlManager controlManager;

    public MigrateSubCommand(ProxyControlXPlugin plugin) {
        super("migrate", ControlXProxyPermission.COMMAND_MIGRATE, "<file | mysql>", "Migrate old data from file or mysql to new database", false);

        this.plugin = plugin;
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        File file = new File(plugin.getBoostrap().getBaseFolder() + "/users");
        if (!file.exists()) {
            sender.sendMessage("no folder users found");
            return;
        }

        File[] files = file.listFiles();
        if (files == null) {
            sender.sendMessage("no files found");
            return;
        }

        sender.sendMessage("converting " + files.length + " files! Watch console for info");

        loadFile(sender, files, 0);
    }

    private void loadFile(ControlXSender sender, File[] files, int fileIndex) {
        ProxyControlXBootstrap boostrap = plugin.getBoostrap();
        if (fileIndex == files.length) {

            new File(boostrap.getBaseFolder() + "/users").delete();
            boostrap.getLogger().info("Migration completed!");
            sender.sendMessage("Migration completed!");
            return;
        }

        File file = files[fileIndex];

        boostrap.getLogger().info("converting file " + file.getName());

        plugin.getScheduler().laterAsync(
                () -> loadControl(sender, files, plugin.provideConfigAdapter(file.toPath()), fileIndex, 1),
                1,
                TimeUnit.SECONDS
        );
    }

    private void loadControl(ControlXSender sender, File[] files, ConfigAdapter configAdapter, int fileIndex, int controlIndex) {
        File file = files[fileIndex];

        String hackerName = configAdapter.getString("name", null);

        String path = "controls." + controlIndex;

        String stafferName = configAdapter.getString(path + ".staff", null);
        if (stafferName == null) {
            file.delete();
            loadFile(sender, files, fileIndex + 1);
            return;
        }

        SavedControl savedControl = new SavedControl(stafferName, hackerName, 0, 0);

        controlManager.saveControl(savedControl, false).thenAccept(status -> {
            if (!status) {
                loadControl(sender, files, configAdapter, fileIndex, controlIndex + 1);
                return;
            }

            loadControl(sender, files, configAdapter, fileIndex, controlIndex + 1);
        });
    }

    @Override
    public List<CommandArgument> getArguments() {
        return List.of(new LiteralCommandArgument(true, List.of("file", "mysql"), (errorSender, arg) -> errorSender.sendMessage(ProxyLanguage.PLAYER_NOT_FOUND.getValue().replace("%name%", arg)) // TODO:
        ));
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            return Stream.of("file", "mysql").filter(suggestion -> suggestion.toLowerCase().startsWith(args[1].toLowerCase())).collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
