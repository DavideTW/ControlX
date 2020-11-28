package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.Control;
import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.utils.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;

public class FinishCommand extends Command {

    private final ControlXBungee plugin;

    public FinishCommand(ControlXBungee plugin){
        super("Finish");
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {

        if (!(sender instanceof ProxiedPlayer)){
            sender.sendMessage(Utils.colorConsolePrefix(Language.ONLY_PLAYER));
            return;
        }

        ProxiedPlayer p = (ProxiedPlayer)sender;

        if (!sender.hasPermission("ControlX.Control")){
            sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
            return;
        }

        if (args.length != 1){
            p.sendMessage(Utils.colorConsolePrefix(Language.FINISH_USAGE));
            return;
        }

        String name = args[0];
        Control c = plugin.getControlFromName(name);

        if(c == null){
            p.sendMessage(Utils.colorConsolePrefix(Language.NON_IN_CONTROL.replaceAll("%hacker%",name)));
            return;
        }

        if (Language.RETURN_HACKER){
            String hacker = c.getHacker();
            String serverHacker = c.getServerHacker();
            ProxiedPlayer q = BungeeCord.getInstance().getPlayer(hacker);
            if(q != null && q.isConnected()){
                q.connect(BungeeCord.getInstance().getServerInfo(serverHacker));
            }
        }

        if (Language.RETURN_STAFFER){
            String serverStaffer = c.getServerStaffer();
            p.connect(BungeeCord.getInstance().getServerInfo(serverStaffer));
        }

        plugin.getControl().remove(c);

        for(ProxiedPlayer q : BungeeCord.getInstance().getPlayers()){
            if (q.hasPermission("ControlX.Finish.Notify")){
                q.sendMessage(Utils.colorConsolePrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));
            }
        }

        BungeeCord.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix(Language.FINISHING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));

    }
}
