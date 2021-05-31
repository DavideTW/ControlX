package me.davidetw.controlx.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import me.davidetw.controlx.velocity.commands.ControlCommand;
import me.davidetw.controlx.velocity.commands.FinishCommand;
import me.davidetw.controlx.velocity.commands.MainCommand;
import me.davidetw.controlx.velocity.commands.TabComplete;
import me.davidetw.controlx.velocity.events.Chat;
import me.davidetw.controlx.velocity.events.PlayerDisconnect;
import me.davidetw.controlx.velocity.events.PluginMessage;
import me.davidetw.controlx.velocity.file.FileManager;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

@Plugin(id = "controlx",
        name = "ControlX",
        version = "1.1.2",
        description = "Simple plugin that allow your staff to control a suspicious player in total safety.",
        authors = {"DavideTW,RobyFasa"})
public class ControlXVelocity {

    @Inject private ProxyServer server;
    @Inject private Logger logger;
    @Inject @DataDirectory private Path data;

    private FileManager fileManager;
    private ControlUtils controlUtils;
    private TabComplete tabComplete;
    private MySQL mySQL;
    private License license;

    @Subscribe
    public void onInitialize(ProxyInitializeEvent event) {
        fileManager = new FileManager(this);
        createLoadFile();
        license = new License(this);
        getServer().getScheduler().buildTask(this,() -> {
            if (license.checkLicense() && license.checkInfo()) {
                createMySQL();
                controlUtils = new ControlUtils(this);
                tabComplete = new TabComplete(this);
                //checkForAuthme();
                registerCommand();
                registerListener();
                sendInfo();
                runTop();
            }
        }).schedule();
    }

    @Subscribe
    public void onInitialize(ProxyShutdownEvent event) {
        if (mySQL != null){
            mySQL.disconnect();
        }
        sendInfo();

        server.getChannelRegistrar().unregister(MinecraftChannelIdentifier.from("controlx:control"));
        server.getChannelRegistrar().unregister(MinecraftChannelIdentifier.from("controlx:finish"));
        server.getChannelRegistrar().unregister(MinecraftChannelIdentifier.from("controlx:command"));
    }

    private void sendInfo() {
        logger.info((Utils.color("   ____            _             ___  __")));
        logger.info((Utils.color("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /")));
        logger.info((Utils.color(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ")));
        logger.info((Utils.color(" | |__| (_) | | | | |_| | | (_) | |/  \\ ")));
        logger.info((Utils.color("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\")));
        logger.info((Utils.color("")));
        logger.info(Utils.color("&3Authors &8» &5TWProject &8[&fv" + getVersion() + "&8]"));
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
            logger.info(Utils.colorPrefixInternal("Error while creating/loading files."));
            e.printStackTrace();
        }
    }

    private void registerListener() {
        if (Language.BLOCK_COMMANDS){
            server.getEventManager().register(this, new Chat(this));
        }
        server.getEventManager().register(this, new PlayerDisconnect(this));
        server.getEventManager().register(this, new PluginMessage(this));
        server.getChannelRegistrar().register(MinecraftChannelIdentifier.from("controlx:control"));
        server.getChannelRegistrar().register(MinecraftChannelIdentifier.from("controlx:finish"));
        server.getChannelRegistrar().register(MinecraftChannelIdentifier.from("controlx:command"));
    }

    private void registerCommand(){
        CommandMeta meta = server.getCommandManager().metaBuilder("control")
                .aliases(Language.CONTROL_ALIASES.toArray(new String[0]))
                .build();
        server.getCommandManager().register(meta, new ControlCommand(this));

        meta = server.getCommandManager().metaBuilder("finish")
                .build();
        server.getCommandManager().register(meta, new FinishCommand(this));

        meta = server.getCommandManager().metaBuilder("bcontrolx")
                .build();
        server.getCommandManager().register(meta, new MainCommand(this));

    }

   /* private void checkForAuthme(){
        Plugin p = ProxyServer.getInstance().getPluginManager().getPlugin("AuthMeBungee");
        if (p instanceof AuthMeBungee){
            isAuthMeEnabled = true;
            logger.info(Utils.colorConsoleInternal("&ePlugin AuthMeBungee found!"));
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
            getServer().getScheduler().buildTask(this,() -> {
                if (Language.DBTYPE.equals("MySQL")) {
                    if (!mySQL.isEmpty("ControlX_Top")) {
                        controlUtils.calcTop();
                    }
                }// else if (fileManager.getCount().getSection("amount").getKeys().size() != 0){
                    controlUtils.calcTop();
                //}
            }).repeat(Language.CALC_TOP_TIME,TimeUnit.SECONDS).schedule();
        }
    }

    public String getVersion(){ return "1.1.2"; }

    public String getNome(){ return "ControlX"; }

    public FileManager getFileManager() { return fileManager; }

    public ControlUtils getControlUtils() { return controlUtils; }

    public MySQL getMySQL() { return mySQL; }

    public ProxyServer getServer() { return server; }

    public Logger getLogger() { return logger; }

    public Path getData() { return data; }

    public TabComplete getTabComplete() { return tabComplete; }

}
