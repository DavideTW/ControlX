package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.MySQL;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.object.ControlDB;
import me.davidetw.controlx.bungee.utils.object.ControlTop;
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
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.math.BigInteger;

public class MainCommand extends Command implements TabExecutor {

    private final ControlXBungee instance;
    private final FileManager fileManager;
    private final ControlUtils controlUtils;
    private final TabComplete tabComplete;
    private MySQL mySQL;

    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public MainCommand(ControlXBungee instance){
        super("BControlX");
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.controlUtils = instance.getControlUtils();
        this.tabComplete = instance.getTabComplete();
        this.mySQL = instance.getMySQL();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (args.length == 0){
            if (sender instanceof ProxiedPlayer){

                ProxiedPlayer p = (ProxiedPlayer)sender;

                if (!p.hasPermission("BControlX.Help")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                p.sendMessage(Utils.colorConsole(""));
                p.sendMessage(Utils.colorConsole("  &eControlX&bVelocity  "));
                p.sendMessage(Utils.colorConsole(""));

                TextComponent message = new TextComponent(Utils.color("  &d/BControlX"));
                message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow this menu.")).create()));
                p.sendMessage(message);

                if(p.hasPermission("BControlX.Reload")){
                    message = new TextComponent(Utils.color("  &d/BControlX reload"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eReload the plugin.")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX reload"));
                    p.sendMessage(message);
                }

               /*if(p.hasPermission("BControlX.Set")){
                    message = new TextComponent(Utils.color("  &d/BControlX set"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eImposta il server dei controlli al server corrente.")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX set"));
                    p.sendMessage(message);
                }*/

                if(p.hasPermission("BControlX.List")){
                    message = new TextComponent(Utils.color("  &d/BControlX list"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow the current controls in progress.")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX list"));
                    p.sendMessage(message);
                }

                if (Language.CONTROL_STAFFER_COUNT){

                    if(p.hasPermission("BControlX.Top")){
                        message = new TextComponent(Utils.color("  &d/BControlX top"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow the top staffers of controls.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX top"));
                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Get")){
                        message = new TextComponent(Utils.color("  &d/BControlX top get <playerName>"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow the number of controls of a staffer.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top get <playerName>"));
                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Set")){
                        message = new TextComponent(Utils.color("  &d/BControlX top set <playerName> <amount>"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eSet the number of controls of a staffer.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top set <playerName> <amount>"));
                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Reset")){
                        message = new TextComponent(Utils.color("  &d/BControlX top reset <playerName>"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eReset the number of controls of a staffer.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top reset <playerName>"));
                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Delete")){
                        message = new TextComponent(Utils.color("  &d/BControlX top delete"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eDelete the top of staffer.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX top delete"));
                        p.sendMessage(message);
                    }

                }

                if (Language.SAVE_CONTROL){

                    if (p.hasPermission("BControlX.Info")){
                        message = new TextComponent(Utils.color("  &d/BControlX info <playerName>"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow general info about the controls of a player.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX info <playerName>"));
                        p.sendMessage(message);
                    }

                    if (p.hasPermission("BControlX.Info.Inspect")){
                        message = new TextComponent(Utils.color("  &d/BControlX info <playerName> <number>"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow info about a specified control of a player.")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX info <playerName> <number>"));
                        p.sendMessage(message);
                    }

                }

                if(p.hasPermission("BControlX.Control")){
                    message = new TextComponent(Utils.color("  &d/Control <playerName>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eControl a player.")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/Control <playerName>"));
                    p.sendMessage(message);
                }

                if(p.hasPermission("BControlX.Finish")){
                    message = new TextComponent(Utils.color("  &d/Finish <playerName>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eEnd to control a player.")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/Finish <playerName>"));
                    p.sendMessage(message);
                }

                p.sendMessage(Utils.colorConsole(""));
                p.sendMessage(Utils.colorConsole("  &f&kI&r &aDeveloped by &cDavideTW &f&kI"));
                p.sendMessage(Utils.colorConsole(""));
            }else{
                sender.sendMessage(Utils.colorConsole(""));
                sender.sendMessage(Utils.colorConsole("  &eControlX&bVelocity  "));
                sender.sendMessage(Utils.colorConsole(""));
                sender.sendMessage(Utils.colorConsole("  &d/BControlX &8- &eShow this menu"));
                sender.sendMessage(Utils.colorConsole("  &d/BControlX reload &8- &eReload the plugin"));
                //sender.sendMessage(Utils.colorConsole("  &d/BControlX set &8- &eImposta il server dei controlli"));
                sender.sendMessage(Utils.colorConsole("  &d/BControlX list &8- &eShow the current controls in progress"));

                if (Language.CONTROL_STAFFER_COUNT){
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX top &8- &eShow the top staffers of controls"));
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX top get <playerName> &8- &eShow the number of controls of a staffer"));
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX top set <playerName> <amount> &8- &eSet the number of controls of a staffer"));
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX top reset <playerName> &8- &eReset the number of controls of a staffer"));
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX top delete &8- &eDelete the top of staffer"));
                }

                if (Language.SAVE_CONTROL){
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX info <playerName> &8- &eShow general info about the controls of a player"));
                    sender.sendMessage(Utils.colorConsole("  &d/BControlX info <playerName> <number> &8- &eShow info about a specified control of a player"));
                }

                sender.sendMessage(Utils.colorConsole("  &d/Control <playerName> &8- &eControl a player"));
                sender.sendMessage(Utils.colorConsole("  &d/Finish <playerName> &7- &eEnd to control a player"));
                sender.sendMessage(Utils.colorConsole(""));
                sender.sendMessage(Utils.colorConsole("  &aDeveloped by &cDavideTW"));
                sender.sendMessage(Utils.colorConsole(""));
            }
        }else if(args.length == 1){

            if(args[0].equalsIgnoreCase("Reload")){

                if(!sender.hasPermission("BControlX.Reload")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                try {
                    if (Language.DBTYPE.equals("MySQL")){
                        mySQL.disconnect();
                    }
                    fileManager.loadConfig();
                    fileManager.loadMessage();

                    if (Language.DBTYPE.equals("MySQL")){
                        if (mySQL == null){
                            instance.createMySQL();
                        }

                        setMySQL(instance.getMySQL());
                        mySQL.dataSource();
                    }
                } catch (IOException e) {
                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while loading files."));
                    e.printStackTrace();
                }

                sender.sendMessage(Utils.colorConsolePrefix(Language.RELOAD));
            /*}else if (args[0].equalsIgnoreCase("Set")){

                if(!sender.hasPermission("BControlX.Set")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if (!(sender instanceof ProxiedPlayer)){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.ONLY_PLAYER));
                    return;
                }

                ProxiedPlayer p = (ProxiedPlayer)sender;
                String name = p.getServer().getInfo().getName();

                if(name.equals(Language.SERVER)){
                    p.sendMessage(Utils.colorConsolePrefix(Language.SERVER_ALREADY.replaceAll("%server%",name)));
                    return;
                }

                fileManager.getConfig().set("control.server",name);

                try {
                    fileManager.saveConfig();
                    fileManager.loadFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                p.sendMessage(Utils.colorConsolePrefix(Language.SERVER_SET.replaceAll("%server%",name)));*/
            }else if (args[0].equalsIgnoreCase("Top")){

                if(!sender.hasPermission("BControlX.Top")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.CONTROL_STAFFER_COUNT){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                    return;
                }

                if(controlUtils.getTop().size() == 0){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_NO_DATA));
                    return;
                }

                for(String s : Language.TOP_HEADER){
                    sender.sendMessage(Utils.colorConsole(s.replaceAll("%time%",controlUtils.getTime())));
                }

                for(ControlTop c : controlUtils.getTop()){
                    sender.sendMessage(Utils.colorConsole(Language.TOP_STAFFER.replaceAll("%pos%","" + (controlUtils.getTop().indexOf(c)+1)).replaceAll("%staffer%",c.getStaffer()).replaceAll("%amount%","" + c.getnControlli())));
                }

                for(String s : Language.TOP_FOOTER){
                    sender.sendMessage(Utils.colorConsole(s.replaceAll("%time%",controlUtils.getTime())));
                }
            }else if (args[0].equalsIgnoreCase("List")){

                if(!sender.hasPermission("BControlX.List")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if (controlUtils.getControl().size() == 0){
                    for (String s : Language.LIST_EMPTY){
                        sender.sendMessage(Utils.colorConsole(s));
                    }
                }else{
                    for (String s : Language.LIST_HEADER){
                        sender.sendMessage(Utils.colorConsole(s.replaceAll("%num%","" + controlUtils.getControl().size())));
                    }

                    for(Control c : controlUtils.getControl()){
                        sender.sendMessage(Utils.colorConsole(Language.LIST_CONTROL.replaceAll("%staffer%",c.getStaffer()).replaceAll("%hacker%",c.getHacker())));
                    }

                    for (String s : Language.LIST_FOOTER){
                        sender.sendMessage(Utils.colorConsole(s));
                    }
                }
            }else{
                sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 2){
            if(args[0].equalsIgnoreCase("top") && args[1].equalsIgnoreCase("delete")){

                    if(!sender.hasPermission("BControlX.Top.Delete")){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                        return;
                    }

                    if (Language.DBTYPE.equals("MySQL")){

                        ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {
                            if (mySQL.isEmpty("ControlX_Top")){
                                sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_LIST_EMPTY));
                                return;
                            }

                            mySQL.clearTable("ControlX_Top");
                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_LIST_DELETE));
                        });
                    }else{

                        if (fileManager.getCount().getSection("amount").getKeys().size() == 0){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_LIST_EMPTY));
                            return;
                        }

                        fileManager.getCount().set("amount",null);
                        try {
                            fileManager.saveCount();
                            fileManager.loadCount();
                            controlUtils.getTop().clear();
                        } catch (IOException e) {
                            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while saving/loading files."));
                            e.printStackTrace();
                        }

                        sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_LIST_DELETE));
                    }
            }else if (args[0].equalsIgnoreCase("info")){

                if(!sender.hasPermission("BControlX.Info")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.SAVE_CONTROL){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                    return;
                }

                String name = args[1];

                if (Language.DBTYPE.equals("MySQL")){

                    ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {

                        if (!mySQL.isPresent("ControlX_History",name)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        int num = mySQL.getLastIdWithName("ControlX_History",name);

                        ControlDB control = mySQL.getControllo(name,num);

                        String dateFirst = control.getDateFirst();
                        String dateLast = control.getDateLast();
                        String nameFile = control.getHacker();

                        sendInfo(sender,num,nameFile,dateFirst,dateLast);
                    });
                }else{

                    File playerFile = new File(instance.getDataFolder(), "users/" + name.toUpperCase() + ".yml");
                    if (!playerFile.exists()) {
                        sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    Configuration playerConfig;

                    try {
                        playerConfig = provider.load(playerFile);
                    } catch (IOException e) {
                        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while loading file " + name + "."));
                        e.printStackTrace();
                        return;
                    }

                    int num = playerConfig.getSection("controls").getKeys().size();
                    String dateFirst = "Never";
                    String dateLast = "Never";
                    String nameFile = playerConfig.getString("name");

                    if (num > 0){
                        dateFirst = playerConfig.getString("controls.1.endDate");
                        dateLast = playerConfig.getString("controls." + num + ".endDate");
                    }

                    sendInfo(sender,num,nameFile,dateFirst,dateLast);

                }

            }else{
                sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 3){
            if(args[0].equalsIgnoreCase("top")){
                if (args[1].equalsIgnoreCase("get")){

                    if(!sender.hasPermission("BControlX.Top.Get")){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                        return;
                    }

                    String name = args[2];

                    if (Language.DBTYPE.equals("MySQL")){

                        ProxyServer.getInstance().getScheduler().runAsync(instance,() ->{

                            if (!mySQL.isPresent("ControlX_Top",name)){
                                sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                                return;
                            }

                            Object amount = mySQL.getControlliStaffer(name);

                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_GET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + amount)));
                        });
                    }else{
                        Object amount = fileManager.getCount().get("amount." + name);

                        if (!(amount instanceof Number)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_GET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + amount)));
                    }
                }else if(args[1].equalsIgnoreCase("reset")){

                    if(!sender.hasPermission("BControlX.Top.Reset")){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                        return;
                    }

                    String name = args[2];
                    if (Language.DBTYPE.equals("MySQL")) {

                        ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {
                            if(mySQL.hasNoValue(name,"ControlX_Top")){
                                sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%name%",name).replaceAll("%count%","" + 0)));
                                return;
                            }

                            mySQL.resetValue(name,"ControlX_Top");

                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_RESET_PLAYER_AMOUNT.replaceAll("%name%",name)));
                        });
                    } else{
                        Object amount = fileManager.getCount().get("amount." + name);

                        if (!(amount instanceof Number)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        int amountFile = ((Number) amount).intValue();

                        if (amountFile == 0){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%name%",name).replaceAll("%count%","" + 0)));
                            return;
                        }

                        fileManager.getCount().set("amount." + name, 0);
                        try {
                            fileManager.saveCount();
                            fileManager.loadCount();
                        } catch (IOException e) {
                            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while saving/loading files."));
                            e.printStackTrace();
                        }

                        sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_RESET_PLAYER_AMOUNT.replaceAll("%name%",name)));
                    }
                }else{
                    sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
                }
            }else if(args[0].equalsIgnoreCase("info")){

                if(!sender.hasPermission("BControlX.Info.Inspect")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.SAVE_CONTROL){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                    return;
                }

                String name = args[1];

                if (Language.DBTYPE.equals("MySQL")){

                    ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {

                        if(!mySQL.isPresent("ControlX_History",name)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        String numberS = args[2];

                        if (!Utils.isNumber(numberS)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.NAN.replaceAll("%string%",numberS)));
                            return;
                        }

                        int number = Integer.parseInt(numberS);

                        if (number <= 0){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + number)));
                            return;
                        }

                        int numberDB = mySQL.getLastIdWithName("ControlX_History",name);

                        if (number > numberDB){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.INFO_DATA_WRONG.replaceAll("%name%",name).replaceAll("%count%","" + numberDB)));
                            return;
                        }

                        ControlDB control = mySQL.getControlloInspect(name,number);

                        String namePlayer = control.getHacker();
                        String staffer = control.getStaffer();
                        String startDate = control.getDateFirst();
                        String endDate = control.getDateLast();

                        for(String s : Language.INFO_PLAYER_INSPECT){
                            sender.sendMessage(Utils.colorConsole(s.replaceAll("%name%",namePlayer).replaceAll("%num%","" + number).replaceAll("%staffer%",staffer).replaceAll("%data-start%",startDate).replaceAll("%data-end%",endDate)));
                        }
                    });
                }else{

                    File playerFile = new File(instance.getDataFolder(), "users/" + name.toUpperCase() + ".yml");

                    if (!playerFile.exists()) {
                        sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    Configuration playerConfig;

                    try {
                        playerConfig = provider.load(playerFile);
                    } catch (IOException e) {
                        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while loading file " + name + "."));
                        e.printStackTrace();
                        return;
                    }

                    String numberS = args[2];

                    if (!Utils.isNumber(numberS)){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NAN.replaceAll("%string%",numberS)));
                        return;
                    }

                    int number = Integer.parseInt(numberS);

                    if (number <= 0){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + number)));
                        return;
                    }

                    int numberFile = playerConfig.getSection("controls").getKeys().size();
                    String namePlayer = playerConfig.getString("name");

                    if (number > numberFile){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.INFO_DATA_WRONG.replaceAll("%name%",namePlayer).replaceAll("%count%","" + numberFile)));
                        return;
                    }

                    String staffer = playerConfig.getString("controls." + number + ".staff");
                    String startDate = playerConfig.getString("controls." + number + ".startDate");
                    String endDate = playerConfig.getString("controls." + number + ".endDate");

                    for(String s : Language.INFO_PLAYER_INSPECT){
                        sender.sendMessage(Utils.colorConsole(s.replaceAll("%name%",namePlayer).replaceAll("%num%","" + number).replaceAll("%staffer%",staffer).replaceAll("%data-start%",startDate).replaceAll("%data-end%",endDate)));
                    }
                }

            }else{
                sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 4){
            if(args[0].equalsIgnoreCase("top") && args[1].equalsIgnoreCase("set")){

                if(!sender.hasPermission("BControlX.Top.Set")){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.CONTROL_STAFFER_COUNT){
                    sender.sendMessage(Utils.colorConsolePrefix(Language.DISABLED));
                    return;
                }

                String name = args[2];

                if (Language.DBTYPE.equals("MySQL")){

                    ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {

                        if (!mySQL.isPresent("ControlX_Top",name)) {
                            sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        String amountS = args[3];

                        if (!Utils.isNumber(amountS)){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.NAN.replaceAll("%string%",amountS)));
                            return;
                        }

                        BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);
                        BigInteger value = new BigInteger(amountS);

                        if (value.compareTo(maxInt) > 0 || value.intValue() < 0) {
                            sender.sendMessage(Utils.colorConsolePrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + value)));
                            return;
                        }

                        int amount = value.intValue();

                        if (mySQL.getControlliStaffer(name) == amount){
                            sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%count%","" + amount).replaceAll("%name%","" + name)));
                            return;
                        }

                        mySQL.updateValue(name,amount,"ControlX_Top");

                        sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + args[3])));
                    });
                }else{
                    Object amountFileObj = fileManager.getCount().get("amount." + name);

                    if (!(amountFileObj instanceof Number)){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    int amountFile = ((Number) amountFileObj).intValue();
                    String amountS = args[3];

                    if (!Utils.isNumber(amountS)){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NAN.replaceAll("%string%",amountS)));
                        return;
                    }

                    BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);
                    BigInteger value = new BigInteger(amountS);

                    if (value.compareTo(maxInt) > 0 || value.intValue() < 0) {
                        sender.sendMessage(Utils.colorConsolePrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + value)));
                        return;
                    }

                    int amount = value.intValue();

                    if(amount == amountFile){
                        sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%count%","" + amount).replaceAll("%name%","" + name)));
                        return;
                    }

                    fileManager.getCount().set("amount." + name, amount);
                    try {
                        fileManager.saveCount();
                        fileManager.loadCount();
                    } catch (IOException e) {
                        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while saving/loading files."));
                        e.printStackTrace();
                    }

                    sender.sendMessage(Utils.colorConsolePrefix(Language.TOP_SET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + args[3])));
                }
            }else{
                sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
            }
        }else{
            sender.sendMessage(Utils.colorConsolePrefix(Language.COMMAND_NOT_FOUND));
        }
    }

    private void sendInfo(CommandSender sender,int num,String nameFile,String dateFirst,String dateLast){
        if (num > 1){
            for(String s : Language.INFO_PLAYER){
                sender.sendMessage(Utils.colorConsole(s.replaceAll("%num%","" + num).replaceAll("%data-first%",dateFirst).replaceAll("%data-last%",dateLast).replaceAll("%name%",nameFile)));
            }
        }else{
            for(String s : Language.INFO_PLAYER_ONLY_1){
                sender.sendMessage(Utils.colorConsole(s.replaceAll("%num%","" + num).replaceAll("%data%",dateFirst).replaceAll("%name%",nameFile)));
            }
        }
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender commandSender, String[] args) {
        return tabComplete.onTabComplete(commandSender,args);
    }

    public void setMySQL(MySQL mySQL) {
        this.mySQL = mySQL;
    }
}
