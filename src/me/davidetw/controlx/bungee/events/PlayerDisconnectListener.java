package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.utils.Control;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.utils.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class PlayerDisconnectListener implements Listener {

    private final ControlXBungee plugin;
    private final ControlUtils controlUtils;

    public PlayerDisconnectListener(ControlXBungee plugin,ControlUtils controlUtils){
        this.plugin = plugin;
        this.controlUtils = controlUtils;
    }

    @EventHandler
    public void onPlayerDisconnect(PlayerDisconnectEvent e){
        Control c = controlUtils.getControlFromName(e.getPlayer().getName());
        if(c != null){
            String hacker = c.getHacker();
            String staffer = c.getStaffer();
            ProxiedPlayer staff = BungeeCord.getInstance().getPlayer(staffer);
            if(staff != null && staff.isConnected()){
                staff.sendMessage(Utils.colorConsole(Language.PLAYER_SLOGGED.replaceAll("%hacker%",hacker)));
                if(Language.RETURN_STAFFER){
                    String serverStafferBefore = c.getServerStaffer();
                    String serverStaffer = staff.getServer().getInfo().getName();
                    if(!serverStafferBefore.equals(serverStaffer)){
                        staff.connect(BungeeCord.getInstance().getServerInfo(serverStaffer));
                    }
                }
            }
            controlUtils.getControl().remove(c);
        }
    }
}
