package me.davidetw.controlx.velocity.events;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;

import java.util.List;

public class Chat {

    private final ControlUtils controlUtils;

    public Chat(ControlXVelocity instance){
        this.controlUtils = instance.getControlUtils();
    }

    @Subscribe
    public void onChat(CommandExecuteEvent e){

        if (!(e.getCommandSource() instanceof Player)){
            return;
        }

        Player p = (Player) e.getCommandSource();
        String playerName = p.getUsername();

        if (controlUtils.getControlFromHacker(playerName) == null){
            return;
        }

        if (startWith(Language.COMMAND_WHITELIST,e.getCommand())){
            return;
        }

        e.setResult(CommandExecuteEvent.CommandResult.denied());
        p.sendMessage(Utils.colorPrefix(Language.NOT_IN_CONTROL));

    }

    private boolean startWith(List<String> list, String s) {
        for(String string : list){
            if (s.toLowerCase().startsWith(string.toLowerCase())){
                return true;
            }
        }
        return false;
    }
}
