package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseGuiAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class ProxyCommandGuiAction extends BaseGuiAction {

    @Override
    public String getType() {
        return "BUNGEE_COMMAND";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(stream);

        String playerName = entity.getName();

        try {
            out.writeUTF("ControlXCommand");
            out.writeUTF(playerName);
            out.writeUTF(getValue().replace("%hacker%", playerName));
        } catch (IOException ignored) {
            return;
        }

        Player player = (Player) entity;

        player.sendPluginMessage(plugin.getJavaPlugin(), "controlx:command", stream.toByteArray());
    }

}
