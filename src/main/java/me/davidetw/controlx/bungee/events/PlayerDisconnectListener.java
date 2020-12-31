package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.io.IOException;

public class PlayerDisconnectListener implements Listener {

    private final ControlUtils controlUtils;
    private final FileManager fileManager;

    public PlayerDisconnectListener(ControlUtils controlUtils, FileManager fileManager){
        this.controlUtils = controlUtils;
        this.fileManager = fileManager;
    }

    @EventHandler
    public void onPlayerDisconnect(PlayerDisconnectEvent e){
        Control c = controlUtils.getControlFromHacker(e.getPlayer().getName());
        if(c != null){
            String hacker = c.getHacker();
            String staffer = c.getStaffer();
            ProxiedPlayer staff = ProxyServer.getInstance().getPlayer(staffer);
            if(staff != null && staff.isConnected()){
                staff.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_SLOGGED.replaceAll("%hacker%",hacker)));
                if(Language.CONTROL_STAFFER_COUNT){
                    fileManager.getCount().set("amount." + staffer,fileManager.getCount().getInt("amount." + staffer) + 1);
                    try {
                        fileManager.saveCount();
                        fileManager.loadCount();
                    } catch (IOException ex) {
                        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel salvare/caricare i file."));
                        ex.printStackTrace();
                    }
                }
                if (Language.SAVE_CONTROL){
                    controlUtils.saveControl(c);
                }
                if(Language.RETURN_STAFFER){
                    String serverStafferBefore = c.getServerStaffer();
                    String serverStaffer = staff.getServer().getInfo().getName();
                    if(!serverStafferBefore.equals(serverStaffer)){
                        staff.connect(ProxyServer.getInstance().getServerInfo(serverStaffer));
                    }
                }
            }
            controlUtils.getControl().remove(c);
        }
    }
}
