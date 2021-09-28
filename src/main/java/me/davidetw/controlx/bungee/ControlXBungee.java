package me.davidetw.controlx.bungee;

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
import me.davidetw.controlx.bungee.utils.Utils;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ControlXBungee extends Plugin {

    private FileManager fileManager;
    private ControlUtils controlUtils;
    private TabComplete tabComplete;
    private MySQL mySQL;
    private License license;

    private static boolean newVersion = false;

    //private boolean isAuthMeEnabled = false;
    //private AuthPlayerManager authPlayerManager;

    @Override
    public void onEnable(){
        fileManager = new FileManager(this);
        createLoadFile();
        license = new License(this);
        ProxyServer.getInstance().getScheduler().runAsync(this, () -> {
            if (license.checkLicense() && license.checkInfo()) {
                createMySQL();
                controlUtils = new ControlUtils(this);
                tabComplete = new TabComplete();
                //checkForAuthme();
                registerCommand();
                registerListener();
                sendInfo();
                runTop();
                checkVersion();
            }
        });
    }

    private void checkVersion() {
        newVersion = (ProxyServer.getInstance().getVersion().contains("1.16") || ProxyServer.getInstance().getVersion().contains("1.17"));
    }

    @Override
    public void onDisable(){
        if (mySQL != null){
            mySQL.disconnect();
        }
        sendInfo();
        getProxy().unregisterChannel("controlx:control");
        getProxy().unregisterChannel("controlx:finish");
        getProxy().unregisterChannel("controlx:command");
    }

    private void sendInfo() {
        getProxy().getConsole().sendMessage((Utils.color("   ____            _             ___  __")));
        getProxy().getConsole().sendMessage((Utils.color("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /")));
        getProxy().getConsole().sendMessage((Utils.color(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ")));
        getProxy().getConsole().sendMessage((Utils.color(" | |__| (_) | | | | |_| | | (_) | |/  \\ ")));
        getProxy().getConsole().sendMessage((Utils.color("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\")));
        getProxy().getConsole().sendMessage((Utils.color("")));
        getProxy().getConsole().sendMessage(Utils.color("&3Authors &8» &5TWProject &8[&fv" + getVersion() + "&8]"));
    }

    private void createLoadFile(){
        try {
            fileManager.createConfig();
            fileManager.loadConfig();
            fileManager.createMessages(Language.LANG);
            fileManager.loadMessage();
            if (Language.CONTROL_STAFFER_COUNT && !Language.DBTYPE.equals("MySQL")){
                fileManager.createCount();
                fileManager.loadCount();
            }
        } catch (IOException e) {
            getProxy().getConsole().sendMessage(Utils.colorConsoleInternal("Error while creating/loading files."));
            e.printStackTrace();
        }
    }

    private void registerListener() {
        if (Language.BLOCK_COMMANDS){
            getProxy().getPluginManager().registerListener(this,new Chat(this));
        }
        getProxy().getPluginManager().registerListener(this,new PlayerDisconnect(this));
        getProxy().getPluginManager().registerListener(this,new PluginMessage());
        getProxy().registerChannel("controlx:control");
        getProxy().registerChannel("controlx:finish");
        getProxy().registerChannel("controlx:command");
    }

    private void registerCommand(){
        getProxy().getPluginManager().registerCommand(this, new MainCommand(this));
        getProxy().getPluginManager().registerCommand(this, new ControlCommand(this,Language.CONTROL_ALIASES.toArray(new String[0])));
        getProxy().getPluginManager().registerCommand(this, new FinishCommand(this));
    }

   /* private void checkForAuthme(){
        Plugin p = ProxyServer.getInstance().getPluginManager().getPlugin("AuthMeBungee");
        if (p instanceof AuthMeBungee){
            isAuthMeEnabled = true;
            getProxy().getConsole().sendMessage(Utils.colorConsoleInternal("&ePlugin AuthMeBungee found!"));
            Injector injector = new InjectorBuilder().addDefaultHandlers("").create();
            authPlayerManager = injector.getSingleton(AuthPlayerManager.class);
        }
    }*/

    public void createMySQL(){
        if (Language.DBTYPE.equals("MySQL")){
            mySQL = new MySQL(this);
        }
    }

    private void runTop(){
        if(Language.CONTROL_STAFFER_COUNT){
            ProxyServer.getInstance().getScheduler().schedule(this, () -> {
                if (Language.DBTYPE.equals("MySQL")) {
                    if (!mySQL.isEmpty("ControlX_Top")) {
                        controlUtils.calcTop();
                    }
                } else if (fileManager.getCount().getSection("amount").getKeys().size() != 0){
                    controlUtils.calcTop();
                }
            },0,Language.CALC_TOP_TIME, TimeUnit.SECONDS);
        }
    }

    public String getVersion(){ return "1.1.4"; }

    public String getNome(){ return "ControlX"; }

    //public boolean isAuthMeEnabled() { return isAuthMeEnabled; }

    public FileManager getFileManager() { return fileManager; }

    public ControlUtils getControlUtils() { return controlUtils; }

    public TabComplete getTabComplete() { return tabComplete; }

    public MySQL getMySQL() { return mySQL; }

    public static boolean isNewVersion() { return newVersion; }

    //public AuthPlayerManager getAuthPlayerManager() { return authPlayerManager; }

}
