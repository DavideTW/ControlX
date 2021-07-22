package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.MySQL;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FinishCommand extends Command implements TabExecutor {

    private final ControlXBungee instance;
    private final ControlUtils controlUtils;
    private final FileManager fileManager;
    private final MySQL mySQL;

    public FinishCommand(ControlXBungee instance){
        super("Finish");
        this.instance = instance;
        this.controlUtils = instance.getControlUtils();
        this.fileManager = instance.getFileManager();
        this.mySQL = instance.getMySQL();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {

        if (!(sender instanceof ProxiedPlayer)){
            sender.sendMessage(Utils.colorConsolePrefix(Language.ONLY_PLAYER));
            return;
        }

        ProxiedPlayer p = (ProxiedPlayer)sender;

        if (!sender.hasPermission("BControlX.Finish")){
            sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
            return;
        }

        if (args.length != 1){
            TextComponent message = new TextComponent(Utils.colorPrefix(Language.FINISH_USAGE));
            message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,Utils.color("/Finish <playerName>")));
            p.sendMessage(message);
            return;
        }

        String name = args[0];
        Control c = controlUtils.getControlFromHacker(name);

        if(c == null){
            p.sendMessage(Utils.colorConsolePrefix(Language.NON_IN_CONTROL.replaceAll("%hacker%",name)));
            return;
        }

        String hackerString = c.getHacker();
        ProxiedPlayer hacker = ProxyServer.getInstance().getPlayer(hackerString);

        if (Language.RETURN_HACKER){
            String serverHackerBefore = c.getServerHacker();
            if(hacker.isConnected()){
                String serverHacker = hacker.getServer().getInfo().getName();
                if(!serverHackerBefore.equals(serverHacker)){
                    hacker.connect(ProxyServer.getInstance().getServerInfo(serverHackerBefore));
                }
            }
        }

        if (Language.RETURN_STAFFER){
            String serverStafferBefore = c.getServerStaffer();
            String serverStaffer = p.getServer().getInfo().getName();
            if (c.getStaffer().equals(p.getName())){
                if(!serverStafferBefore.equals(serverStaffer)){
                    p.connect(ProxyServer.getInstance().getServerInfo(serverStafferBefore));
                }
            }
        }

        Utils.sendToBukkit("controlx:finish",p.getName() + ":" + hacker.getName(), ProxyServer.getInstance().getServerInfo(Language.SERVER));

        if(hacker.isConnected()){
            hacker.sendMessage(Utils.colorConsolePrefix(Language.FINISHING_HACKER));
        }

        if(Language.CONTROL_STAFFER_COUNT){

            if (Language.DBTYPE.equals("MySQL")){
                ProxyServer.getInstance().getScheduler().runAsync(instance,() -> mySQL.addValueTop(p.getName()));
            }else{
                fileManager.getCount().set("amount." + p.getName(),fileManager.getCount().getInt("amount." + p.getName()) + 1);
                try {
                    fileManager.saveCount();
                    fileManager.loadCount();
                } catch (IOException e) {
                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while saving/loading files."));
                    e.printStackTrace();
                }
            }
        }

        if (Language.SAVE_CONTROL){
            controlUtils.saveControl(c);
        }

        controlUtils.getControl().remove(c);

        for(ProxiedPlayer q : ProxyServer.getInstance().getPlayers()){
            if (q.hasPermission("BControlX.Finish.Notify")){
                TextComponent message = new TextComponent(Utils.colorPrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));
                message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eClick to view information about the control.")).create()));
                message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX info " + name + " " + c.getId()));
                q.sendMessage(message);
            }
        }

        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));

    }

    @Override
    public Iterable<String> onTabComplete(CommandSender commandSender, String[] strings) {
        if (commandSender instanceof ProxiedPlayer && commandSender.hasPermission("BControlX.Finish")){
            List<String> suggestion = new ArrayList<>();
            for(Control c : controlUtils.getControl()){
                suggestion.add(c.getHacker());
            }
            suggestion.removeIf(s -> !s.toLowerCase().startsWith(strings[0].toLowerCase()));
            return suggestion;
        }
        return new ArrayList<>();
    }
}
