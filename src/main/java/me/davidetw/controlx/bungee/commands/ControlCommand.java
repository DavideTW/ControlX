package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;

import me.davidetw.controlx.bungee.utils.object.SpecialMessage;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.Title;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ControlCommand extends Command implements TabExecutor {

    private final ControlUtils controlUtils;
    private final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public ControlCommand(ControlXBungee instance,String... aliases){
        super("Control","",aliases);
        this.controlUtils = instance.getControlUtils();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {

        if (!sender.hasPermission("BControlX.Control")){
            sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
            return;
        }

        if(!(sender instanceof ProxiedPlayer)){
            sender.sendMessage(Utils.colorConsolePrefix(Language.ONLY_PLAYER));
            return;
        }

        ProxiedPlayer p = (ProxiedPlayer)sender;

        if (args.length != 1){
            TextComponent message = new TextComponent(Utils.colorPrefix(Language.CONTROL_USAGE));
            message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,Utils.color("/Control <playerName>")));
            p.sendMessage(message);
            return;
        }

        if (Language.SERVER.equals("DEFAULT")){
            sender.sendMessage(Utils.colorConsolePrefix(Language.SERVER_NOT_SET));
            return;
        }

        ServerInfo server = ProxyServer.getInstance().getServerInfo(Language.SERVER);

        if (server.getSocketAddress() == null) {
            p.sendMessage(Utils.colorConsolePrefix(Language.SERVER_NULL));
            return;
        }

        String ip = server.getSocketAddress().toString().replaceAll("/","").split(":")[0];

        if (ip.equals("localhost") || ip.equals("127.0.0.1") || ip.equals("localhost127.0.0.1")){
            try {
                ip = InetAddress.getLocalHost().toString().split("/")[1];
            } catch (UnknownHostException e) {
                e.printStackTrace();
            }
        }

        String port = server.getSocketAddress().toString().replaceAll("/","").split(":")[1];

        if (!isOnline(ip,port)){
            p.sendMessage(Utils.colorConsolePrefix(Language.SERVER_OFFLINE));
            return;
        }

        String name = args[0];
        ProxiedPlayer hacker = ProxyServer.getInstance().getPlayer(name);

        if (hacker == null || !hacker.isConnected()){
            p.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_EXIST.replaceAll("%hacker%",name)));
            return;
        }

        if (name.equalsIgnoreCase(p.getName())){
            p.sendMessage(Utils.colorConsolePrefix(Language.CANNOT_CONTROL_YOURSELF));
            return;
        }

        if (hacker.hasPermission("ControlX.Control.Exempt")){
            p.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_EXEMPT.replaceAll("%hacker%",name)));
            return;
        }

        /*if (instance.isAuthMeEnabled()){

            AuthPlayer toRegister = authPlayerManager.getAuthPlayer(name);

            if (!toRegister.isLogged()){
                p.sendMessage(Utils.colorConsolePrefix(Language.NOT_LOGGED.replaceAll("%hacker%",name)));
                return;
            }
        }*/

        if (controlUtils.getControlFromHacker(name) != null){
            p.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_ALREADY_IN_CONTROL.replaceAll("%hacker%",name)));
            return;
        }

        Control control = controlUtils.getControlFromStaffer(p.getName());
        if (control != null){
            p.sendMessage(Utils.colorConsolePrefix(Language.ONLY_ONE_CONTROL.replaceAll("%hacker%",control.getHacker())));
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        String time = dtf.format(now);

        Control c = new Control(p.getName(),p.getServer().getInfo().getName(),hacker.getName(),hacker.getServer().getInfo().getName(),time);
        controlUtils.getControl().add(c);

        if(!p.getServer().getInfo().equals(server)){
            p.connect(server);
        }

        if(!hacker.getServer().getInfo().equals(server)){
            hacker.connect(server);
        }

        sendMessages(p,hacker.getName());

        if (Language.TITLE_ENABLED) {
            Title title = ProxyServer.getInstance().createTitle();
            title.title(new TextComponent(Language.TITLE));
            title.stay(Language.TITLE_STAY);
            title.fadeIn(Language.TITLE_FADE_IN);
            title.fadeOut(Language.TITLE_FADE_OUT);
            hacker.sendTitle(title);
        }

        if (Language.SUBTITLE_ENABLED) {
            Title subtitle = ProxyServer.getInstance().createTitle();
            subtitle.subTitle(new TextComponent(Language.SUBTITLE));
            subtitle.stay(Language.SUBTITLE_STAY);
            subtitle.fadeIn(Language.SUBTITLE_FADE_IN);
            subtitle.fadeOut(Language.SUBTITLE_FADE_OUT);
            hacker.sendTitle(subtitle);
        }

        for(ProxiedPlayer q : ProxyServer.getInstance().getPlayers()){
            if (q.hasPermission("BControlX.Control.Notify")){
                q.sendMessage(Utils.colorConsolePrefix(Language.CONTROLLING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));
            }
        }

        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix(Language.CONTROLLING.replaceAll("%hacker%",name).replaceAll("%staff%",p.getName())));

        Utils.sendToBukkit("controlx:control",p.getName() + ":" + hacker.getName(),server);
    }

    private boolean isOnline(String ADDRESS, String PORT){
        try {
            Socket s = new Socket();
            s.connect(new InetSocketAddress(ADDRESS, Integer.parseInt(PORT)), 100);
            s.close();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender commandSender, String[] strings) {
        if (commandSender instanceof ProxiedPlayer && commandSender.hasPermission("BControlX.Control")){
            List<String> suggestion = new ArrayList<>();
            for(ProxiedPlayer p : ProxyServer.getInstance().getPlayers()){
                if (!p.hasPermission("BControlX.Control.Exempt")){
                    suggestion.add(p.getName());
                }
            }
            suggestion.removeIf(s -> !s.toLowerCase().startsWith(strings[0].toLowerCase()));
            return suggestion;
        }
        return new ArrayList<>();
    }

    public void sendMessages(ProxiedPlayer player,String target){
        player.sendMessage(Utils.colorConsolePrefix(Language.CONTROLLING_INFO_MESSAGE.replace("%hacker%",target)));

        TextComponent finalText = new TextComponent("");
        for(SpecialMessage specialMessage : Language.CONTROLLING_INFO_SPECIAL_MESSAGES){
            TextComponent message = new TextComponent(Utils.color(specialMessage.getText()));

            message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color(specialMessage.getHoverMessage())).create()));
            message.setClickEvent(new ClickEvent(specialMessage.getClickAction(),specialMessage.getClickMessage().replace("%hacker%",target)));

            finalText.addExtra(message);
            finalText.addExtra(" ");
        }
        player.sendMessage(finalText);
    }
}
