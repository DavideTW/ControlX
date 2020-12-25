package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;

import java.io.IOException;

public class FinishCommand extends Command {

    private final ControlUtils controlUtils;
    private final FileManager fileManager;

    public FinishCommand(ControlUtils controlUtils, FileManager fileManager){
        super("Finish");
        this.controlUtils = controlUtils;
        this.fileManager = fileManager;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {

        if (!(sender instanceof ProxiedPlayer)){
            sender.sendMessage(Utils.colorConsolePrefix(Language.ONLY_PLAYER));
            return;
        }

        ProxiedPlayer p = (ProxiedPlayer)sender;

        if (!sender.hasPermission("ControlX.Finish")){
            sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
            return;
        }

        if (args.length != 1){
            TextComponent message = new TextComponent(Utils.colorPrefix(Language.FINISH_USAGE));
            message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,Utils.color("/Finish <nomePlayer>")));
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
        ProxiedPlayer hacker = BungeeCord.getInstance().getPlayer(hackerString);

        if (Language.RETURN_HACKER){
            String serverHackerBefore = c.getServerHacker();
            if(hacker != null && hacker.isConnected()){
                String serverHacker = hacker.getServer().getInfo().getName();
                if(!serverHackerBefore.equals(serverHacker)){
                    hacker.connect(BungeeCord.getInstance().getServerInfo(serverHacker));
                }
            }
        }

        if (Language.RETURN_STAFFER){
            String serverStafferBefore = c.getServerStaffer();
            String serverStaffer = p.getServer().getInfo().getName();
            if(!serverStafferBefore.equals(serverStaffer)){
                p.connect(BungeeCord.getInstance().getServerInfo(serverStaffer));
            }
        }

        Utils.sendToBukkit("controlx:finish",p.getName() + ":" + hacker.getName(), BungeeCord.getInstance().getServerInfo(Language.SERVER));

        if(hacker != null){
            hacker.sendMessage(Utils.colorConsolePrefix(Language.FINISHINGHACKER));
        }

        if(Language.CONTROL_STAFFER_COUNT){
            fileManager.getCount().set("amount." + p.getName(),fileManager.getCount().getInt("amount." + p.getName()) + 1);
            try {
                fileManager.saveCount();
                fileManager.loadCount();
            } catch (IOException e) {
                BungeeCord.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel salvare/caricare i file."));
                e.printStackTrace();
                return;
            }
        }

        if (Language.SAVE_CONTROL){
            controlUtils.saveControl(c);
        }

        controlUtils.getControl().remove(c);

        for(ProxiedPlayer q : BungeeCord.getInstance().getPlayers()){
            if (q.hasPermission("ControlX.Finish.Notify")){
                q.sendMessage(Utils.colorConsolePrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));
            }
        }

        BungeeCord.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));

    }
}
