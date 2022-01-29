package me.davidetw.controlx.velocity.commands;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.MySQL;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;
import me.davidetw.controlx.velocity.utils.object.Control;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FinishCommand implements SimpleCommand {

    private final ControlXVelocity instance;
    private final ControlUtils controlUtils;
    private final MySQL mySQL;

    public FinishCommand(ControlXVelocity instance){
        this.instance = instance;
        this.controlUtils = instance.getControlUtils();
        this.mySQL = instance.getMySQL();
    }

    @Override
    public void execute(SimpleCommand.Invocation invocation) {

        CommandSource sender = invocation.source();
        String[] args = invocation.arguments();

        if (!(sender instanceof Player)){
            sender.sendMessage(Utils.colorPrefix(Language.ONLY_PLAYER));
            return;
        }

        Player p = (Player)sender;

        if (!p.hasPermission("BControlX.Finish")){
            p.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
            return;
        }

        if (args.length != 1){
            p.sendMessage(Utils.colorPrefix(Language.FINISH_USAGE));
            return;
            /*
            TextComponent message = new TextComponent(Utils.colorPrefix(Language.FINISH_USAGE));
            message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, Utils.color("/Finish <playerName>")));
            p.sendMessage(message);
            return;*/
        }

        String name = args[0];
        Control c = controlUtils.getControlFromHacker(name);

        if(c == null){
            p.sendMessage(Utils.colorPrefix(Language.NON_IN_CONTROL.replaceAll("%hacker%",name)));
            return;
        }

        String hackerString = c.getHacker();
        Optional<Player> hackerP = instance.getServer().getPlayer(hackerString);

        if (Language.RETURN_HACKER){
            String serverHackerBefore = c.getServerHacker();
            if(hackerP.isPresent()){
                Player hacker = hackerP.get();;
                String serverHacker = hacker.getCurrentServer().get().getServerInfo().getName();
                if(!serverHackerBefore.equals(serverHacker)){
                    hacker.createConnectionRequest(instance.getServer().getServer(serverHackerBefore).get()).connect();
                }
            }
        }

        if (Language.RETURN_STAFFER){
            String serverStafferBefore = c.getServerStaffer();
            String serverStaffer = p.getCurrentServer().get().getServerInfo().getName();
            if (c.getStaffer().equals(p.getUsername())){
                if(!serverStafferBefore.equals(serverStaffer)){
                    p.createConnectionRequest(instance.getServer().getServer(serverStafferBefore).get()).connect();
                }
            }
        }

        Utils.sendToBukkit("controlx:finish",instance.getServer().getServer(Language.SERVER).get(),p.getUsername() + ":" + hackerString);

        hackerP.ifPresent(player -> player.sendMessage(Utils.colorPrefix(Language.FINISHING_HACKER)));

        if(Language.CONTROL_STAFFER_COUNT){

            if (Language.DBTYPE.equals("MySQL")){
                instance.getServer().getScheduler().buildTask(instance,() -> mySQL.addValueTop(p.getUsername()));
            }else{
                controlUtils.addCountControl(p);
            }
        }

        if (Language.SAVE_CONTROL){
            controlUtils.saveControl(c);
        }

        controlUtils.getControl().remove(c);

        for(Player q : instance.getServer().getAllPlayers()){
            if (q.hasPermission("BControlX.Finish.Notify")){
                Component message = Utils.colorPrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getUsername()))
                        .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX info " + name + " " + c.getId()))
                        .hoverEvent(Utils.colorConsole("&eClick to view information about the control."));

                q.sendMessage(message);
            }
        }

        instance.getLogger().info(Utils.colorPrefixConsole(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getUsername())));

    }

    @Override
    public List<String> suggest(Invocation invocation) {
        if (invocation.source() instanceof Player && invocation.source().hasPermission("BControlX.Finish")){
            List<String> suggestion = new ArrayList<>();
            for(Control c : controlUtils.getControl()){
                suggestion.add(c.getHacker());
            }
            if (invocation.arguments().length > 0){
                suggestion.removeIf(s -> !s.toLowerCase().startsWith(invocation.arguments()[0].toLowerCase()));
            }
            return suggestion;
        }
        return new ArrayList<>();
    }
}
