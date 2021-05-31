package me.davidetw.controlx.velocity.events;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.MySQL;
import me.davidetw.controlx.velocity.file.FileManager;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;
import me.davidetw.controlx.velocity.utils.object.Control;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class PlayerDisconnect {

    private final ControlXVelocity instance;
    private final ControlUtils controlUtils;
    private final FileManager fileManager;
    private final MySQL mySQL;

    public PlayerDisconnect(ControlXVelocity instance){
        this.instance = instance;
        this.controlUtils = instance.getControlUtils();
        this.fileManager = instance.getFileManager();
        this.mySQL = instance.getMySQL();
    }

    @Subscribe
    public void onPlayerDisconnect(DisconnectEvent e){
        Control c = controlUtils.getControlFromHacker(e.getPlayer().getUsername());
        if(c != null){
            String hacker = c.getHacker();
            String stafferName = c.getStaffer();
            Optional<Player> staffer = instance.getServer().getPlayer(stafferName);
            if(staffer.isPresent()){
                Player staff = staffer.get();
                staff.sendMessage(Utils.colorPrefix(Language.PLAYER_SLOGGED.replaceAll("%hacker%",hacker)));
                if (Language.CONTROL_SLOG_COMMANDS.size() > 0){
                    for(String s : Language.CONTROL_SLOG_COMMANDS){
                        instance.getServer().getCommandManager().executeAsync(instance.getServer().getConsoleCommandSource(),s.replace("%hacker%",hacker));
                    }
                }
                if(Language.CONTROL_STAFFER_COUNT){
                    if (Language.DBTYPE.equals("MySQL")) {
                        instance.getServer().getScheduler().buildTask(instance,() -> mySQL.addValueTop(staff.getUsername())).schedule();
                    }else{
                       controlUtils.addCountControl(staff);
                    }
                }
                if (Language.SAVE_CONTROL){
                    controlUtils.saveControl(c);
                }
                if(Language.RETURN_STAFFER){
                    String serverStafferBefore = c.getServerStaffer();
                    String serverStaffer = staff.getCurrentServer().get().getServerInfo().getName();
                    if(!serverStafferBefore.equals(serverStaffer)){
                        staff.createConnectionRequest(instance.getServer().getServer(serverStafferBefore).get());
                    }
                }
            }
            controlUtils.getControl().remove(c);
        }
    }
}
