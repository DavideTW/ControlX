package me.davidetw.controlx.bungee;

import fr.xephi.authmebungee.AuthMeBungee;
import me.davidetw.controlx.bungee.commands.ControlCommand;
import me.davidetw.controlx.bungee.commands.FinishCommand;
import me.davidetw.controlx.bungee.commands.HelpCommand;
import me.davidetw.controlx.bungee.events.ChatListener;
import me.davidetw.controlx.bungee.utils.Control;
import me.davidetw.controlx.bungee.utils.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.event.EventHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ControlXBungee extends Plugin implements Listener {

    private FileManager fm;
    private static boolean isAuthMeEnabled = false;
    private final List<Control> control = new ArrayList<>();

    @Override
    public void onEnable(){
        fm = new FileManager(this);
        CommandSender console = this.getProxy().getConsole();
        try {
            fm.createConfig();
            fm.loadConfig();
        } catch (IOException e) {
            console.sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare/creare i file."));
            e.printStackTrace();
            return;
        }
        this.registerCommand();
        BungeeCord.getInstance().getPluginManager().registerListener(this,this);
        Plugin p = BungeeCord.getInstance().getPluginManager().getPlugin("AuthMeBungee");
        if (p instanceof AuthMeBungee){
            isAuthMeEnabled = true;
            console.sendMessage(Utils.colorConsole("[ControlXBungee] &ePlugin AuthMeBungee Trovato! "));
        }
        console.sendMessage((Utils.colorConsole("")));
        console.sendMessage((Utils.colorConsole("")));
        console.sendMessage(Utils.colorConsole("&eControlX&bBungee&8 [&fv" + this.getDescription().getVersion() + "&8] &7- &aPlugin abilitato"));
        sendInfo(console);
    }

    @Override
    public void onDisable(){
        CommandSender console = this.getProxy().getConsole();
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color("&eControlX&bBungee &8[&fv" + this.getDescription().getVersion() + "&8] &7- &cPlugin disabilitato"));
        sendInfo(console);
    }

    private void sendInfo(CommandSender console) {
        console.sendMessage(Utils.color("&3Autore &8» &5DavideTW"));
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color("&6Spigot &8» &7https://www.spigotmc.org/members/davidetw.1121928/"));
        console.sendMessage(Utils.color("&bTelegram &8» &7https://t.me/DavideTW &f-&7 @DavideTW"));
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color(""));
    }

    private void registerCommand(){
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new HelpCommand(fm));
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new ControlCommand(this));
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new FinishCommand(this));
        this.getProxy().getPluginManager().registerListener(this,new ChatListener(this));
    }

    public boolean isAuthMeEnabled() { return isAuthMeEnabled; }

    public List<Control> getControl() { return control; }

    public Control getControlFromName(String hacker){
        for(Control c : control){
            if (c.getHacker().equals(hacker)){
                return c;
            }
        }
        return null;
    }

    @EventHandler
    public void onPlayerDisconnect(PlayerDisconnectEvent e){
        Control c = getControlFromName(e.getPlayer().getName());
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
            getControl().remove(c);
        }
    }
}
