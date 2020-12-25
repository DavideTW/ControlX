package me.davidetw.controlx.bungee;

import fr.xephi.authmebungee.AuthMeBungee;
import me.davidetw.controlx.bungee.commands.ControlCommand;
import me.davidetw.controlx.bungee.commands.FinishCommand;
import me.davidetw.controlx.bungee.commands.MainCommand;
import me.davidetw.controlx.bungee.events.ChatListener;
import me.davidetw.controlx.bungee.events.PlayerDisconnectListener;
import me.davidetw.controlx.bungee.events.TabCompleteListener;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ControlXBungee extends Plugin implements Listener {

    private FileManager fileManager;
    private ControlUtils controlUtils;

    private static boolean isAuthMeEnabled = false;

    @Override
    public void onEnable(){
        fileManager = new FileManager(this);
        CommandSender console = this.getProxy().getConsole();
        try {
            fileManager.createFile();
            fileManager.loadFile();
            if(Language.CONTROL_STAFFER_COUNT){
                fileManager.createCount();
                fileManager.loadCount();
            }
        } catch (IOException e) {
            console.sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare/creare i file."));
            e.printStackTrace();
            return;
        }
        controlUtils = new ControlUtils(this, fileManager);
        this.registerCommand();
        this.registerListener();
        Plugin p = BungeeCord.getInstance().getPluginManager().getPlugin("AuthMeBungee");
        if (p instanceof AuthMeBungee){
            isAuthMeEnabled = true;
            console.sendMessage(Utils.colorConsole("[ControlXBungee] &ePlugin AuthMeBungee Trovato! "));
        }
        console.sendMessage((Utils.colorConsole("")));
        console.sendMessage(Utils.colorConsole("&eControlX&bBungee&8 [&fv" + this.getDescription().getVersion() + "&8]"));
        console.sendMessage(Utils.colorConsole("&7- &aPlugin abilitato"));
        sendInfo(console);
        if(Language.CONTROL_STAFFER_COUNT){
            BungeeCord.getInstance().getScheduler().schedule(this, new Runnable() {
                @Override
                public void run() {
                    if (fileManager.getCount().getSection("amount").getKeys().size() != 0){
                        controlUtils.calcTop();
                    }
                }
            },0,Language.CALC_TOP_TIME, TimeUnit.SECONDS);
        }
    }

    @Override
    public void onDisable(){
        CommandSender console = this.getProxy().getConsole();
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color("&eControlX&bBungee &8[&fv" + this.getDescription().getVersion() + "&8]"));
        console.sendMessage(Utils.color("&7- &cPlugin disabilitato"));
        sendInfo(console);
    }

    private void sendInfo(CommandSender console) {
        console.sendMessage(Utils.color("&3Autore &8» &5DavideTW"));
        console.sendMessage(Utils.color(""));
        console.sendMessage(Utils.color("&6Spigot &8» &7https://www.spigotmc.org/members/davidetw.1121928/"));
        console.sendMessage(Utils.color("&bTelegram &8» &7https://t.me/DavideTW &f-&7 @DavideTW"));
        console.sendMessage(Utils.color(""));
    }

    private void registerListener() {
        if (Language.BLOCK_COMMANDS){
            this.getProxy().getPluginManager().registerListener(this,new ChatListener(controlUtils));
        }
        this.getProxy().getPluginManager().registerListener(this,new PlayerDisconnectListener(controlUtils, fileManager));
        this.getProxy().getPluginManager().registerListener(this,new TabCompleteListener(controlUtils, fileManager));
        this.getProxy().registerChannel("controlx:control");
        this.getProxy().registerChannel("controlx:finish");
    }

    private void registerCommand(){
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new MainCommand(this, fileManager, controlUtils));
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new ControlCommand(this,controlUtils));
        this.getProxy().getPluginManager().registerCommand((Plugin)this, (Command)new FinishCommand(controlUtils, fileManager));
    }

    public boolean isAuthMeEnabled() { return isAuthMeEnabled; }

}
