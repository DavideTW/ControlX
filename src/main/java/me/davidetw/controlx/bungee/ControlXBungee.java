package me.davidetw.controlx.bungee;

import fr.xephi.authmebungee.AuthMeBungee;

import fr.xephi.authmebungee.libs.jalu.injector.Injector;
import fr.xephi.authmebungee.libs.jalu.injector.InjectorBuilder;
import fr.xephi.authmebungee.services.AuthPlayerManager;
import me.davidetw.controlx.bungee.commands.ControlCommand;
import me.davidetw.controlx.bungee.commands.FinishCommand;
import me.davidetw.controlx.bungee.commands.MainCommand;
import me.davidetw.controlx.bungee.commands.TabComplete;
import me.davidetw.controlx.bungee.events.Chat;
import me.davidetw.controlx.bungee.events.PlayerDisconnect;
import me.davidetw.controlx.bungee.events.PluginMessage;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.License;
import me.davidetw.controlx.bungee.utils.Utils;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ControlXBungee extends Plugin implements Listener {

    private FileManager fileManager;
    private ControlUtils controlUtils;
    private TabComplete tabComplete;

    private boolean isAuthMeEnabled = false;
    private AuthPlayerManager authPlayerManager;

    @Override
    public void onEnable(){
        fileManager = new FileManager(this);
        this.createLoadFile();
        checkLicense();
        controlUtils = new ControlUtils(this, fileManager);
        tabComplete = new TabComplete(fileManager);
        this.checkForAuthme();
        this.registerCommand();
        this.registerListener();
        this.sendInfo();

        if(Language.CONTROL_STAFFER_COUNT){
            ProxyServer.getInstance().getScheduler().schedule(this, new Runnable() {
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
        this.sendInfo();
        this.getProxy().unregisterChannel("controlx:control");
        this.getProxy().unregisterChannel("controlx:finish");
        this.getProxy().unregisterChannel("controlx:command");
    }

    private void checkLicense(){
        License l = new License(this,fileManager);
        l.checkLicense();
        l.checkBan();
        l.checkInfo();
    }

    private void sendInfo() {
        this.getProxy().getConsole().sendMessage((Utils.color("")));
        this.getProxy().getConsole().sendMessage((Utils.color("   ____            _             ___  __")));
        this.getProxy().getConsole().sendMessage((Utils.color("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /")));
        this.getProxy().getConsole().sendMessage((Utils.color(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ")));
        this.getProxy().getConsole().sendMessage((Utils.color(" | |__| (_) | | | | |_| | | (_) | |/  \\ ")));
        this.getProxy().getConsole().sendMessage((Utils.color("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\")));
        this.getProxy().getConsole().sendMessage((Utils.color("")));
        this.getProxy().getConsole().sendMessage(Utils.color("&3Autore &8» &5DavideTW &8[&fv" + this.getDescription().getVersion() + "&8]"));
        this.getProxy().getConsole().sendMessage(Utils.color("&6Spigot &8» &7https://www.spigotmc.org/members/davidetw.1121928/"));
        this.getProxy().getConsole().sendMessage(Utils.color("&bTelegram &8» &7https://t.me/DavideTW &f-&7 @DavideTW"));
        this.getProxy().getConsole().sendMessage(Utils.color(""));
    }

    private void createLoadFile(){
        try {
            fileManager.createFile();
            fileManager.loadFile();
            if (Language.CONTROL_STAFFER_COUNT){
                fileManager.loadCount();
            }
        } catch (IOException e) {
            this.getProxy().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare/creare i file."));
            e.printStackTrace();
        }
    }

    private void registerListener() {
        if (Language.BLOCK_COMMANDS){
            this.getProxy().getPluginManager().registerListener(this,new Chat(fileManager, controlUtils));
        }
        this.getProxy().getPluginManager().registerListener(this,new PlayerDisconnect(controlUtils, fileManager));
        this.getProxy().getPluginManager().registerListener(this,new PluginMessage());
        this.getProxy().registerChannel("controlx:control");
        this.getProxy().registerChannel("controlx:finish");
        this.getProxy().registerChannel("controlx:command");
    }

    private void registerCommand(){
        this.getProxy().getPluginManager().registerCommand(this, new MainCommand(this, fileManager, controlUtils, tabComplete));
        this.getProxy().getPluginManager().registerCommand(this, new ControlCommand(this,controlUtils, authPlayerManager));
        this.getProxy().getPluginManager().registerCommand(this, new FinishCommand(controlUtils, fileManager));
    }

    private void checkForAuthme(){
        Plugin p = ProxyServer.getInstance().getPluginManager().getPlugin("AuthMeBungee");
        if (p instanceof AuthMeBungee){
            isAuthMeEnabled = true;
            this.getProxy().getConsole().sendMessage(Utils.colorPrefix("&ePlugin AuthMeBungee Trovato!"));
            Injector injector = new InjectorBuilder().addDefaultHandlers("").create();
            authPlayerManager = injector.getSingleton(AuthPlayerManager.class);
        }
    }

    public String getVersione(){ return "1.0"; }

    public String getNome(){ return "ControlX"; }

    public boolean isAuthMeEnabled() { return isAuthMeEnabled; }

}
