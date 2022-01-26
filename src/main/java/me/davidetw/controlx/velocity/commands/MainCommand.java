package me.davidetw.controlx.velocity.commands;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.MySQL;
import me.davidetw.controlx.velocity.file.FileManager;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;
import me.davidetw.controlx.velocity.utils.object.Control;
import me.davidetw.controlx.velocity.utils.object.ControlDB;
import me.davidetw.controlx.velocity.utils.object.ControlTop;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MainCommand implements SimpleCommand {

    private final ControlXVelocity instance;
    private final FileManager fileManager;
    private final ControlUtils controlUtils;
    private final TabComplete tabComplete;
    private MySQL mySQL;

    public MainCommand(ControlXVelocity instance){
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.controlUtils = instance.getControlUtils();
        this.tabComplete = instance.getTabComplete();
        this.mySQL = instance.getMySQL();
    }

    @Override
    public void execute(Invocation invocation) {
        
        CommandSource sender = invocation.source();
        String[] args = invocation.arguments();

        if (args.length == 0){
            if (sender instanceof Player){

                Player p = (Player) sender;

                if (!p.hasPermission("BControlX.Help")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return;
                }

                p.sendMessage(Utils.colorConsole(""));
                p.sendMessage(Utils.colorConsole("  &eControlX&bVelocity  "));
                p.sendMessage(Utils.colorConsole(""));

                Component message = Utils.colorConsole("  &d/BControlX")
                        .hoverEvent(Utils.colorConsole("&eShow this menu."));

                p.sendMessage(message);

                if(p.hasPermission("BControlX.Reload")){
                    message = Utils.colorConsole("  &d/BControlX reload")
                            .hoverEvent(Utils.colorConsole("&eReload the plugin."))
                            .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX reload"));

                    p.sendMessage(message);
                }

                if(p.hasPermission("BControlX.List")){
                    message = Utils.colorConsole("  &d/BControlX list")
                            .hoverEvent(Utils.colorConsole("&eShow the current controls in progress."))
                            .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX list"));

                    p.sendMessage(message);
                }

                if (Language.CONTROL_STAFFER_COUNT){

                    if(p.hasPermission("BControlX.Top")){
                        message = Utils.colorConsole("  &d/BControlX top")
                                .hoverEvent(Utils.colorConsole("&eShow the top staffers of controls."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX top"));

                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Get")){
                        message = Utils.colorConsole("  &d/BControlX top get <playerName>")
                                .hoverEvent(Utils.colorConsole("&eShow the number of controls of a staffer."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top get <playerName>"));

                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Set")){
                        message = Utils.colorConsole("  &d/BControlX top set <playerName> <amount>")
                                .hoverEvent(Utils.colorConsole("&eSet the number of controls of a staffer."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top set <playerName> <amount>"));

                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Reset")){
                        message = Utils.colorConsole("  &d/BControlX top reset <playerName>")
                                .hoverEvent(Utils.colorConsole("&eReset the number of controls of a staffer."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX top reset <playerName>"));

                        p.sendMessage(message);
                    }

                    if(p.hasPermission("BControlX.Top.Delete")){
                        message = Utils.colorConsole("  &d/BControlX top delete")
                                .hoverEvent(Utils.colorConsole("&eDelete the top of staffer."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND,"/BControlX top delete"));

                        p.sendMessage(message);
                    }

                }

                if (Language.SAVE_CONTROL){

                    if (p.hasPermission("BControlX.Info")){
                        message = Utils.colorConsole("  &d/BControlX info <playerName>")
                                .hoverEvent(Utils.colorConsole("&eShow general info about the controls of a player."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX info <playerName>"));

                        p.sendMessage(message);
                    }

                    if (p.hasPermission("BControlX.Info.Inspect")){
                        message = Utils.colorConsole("  &d/BControlX info <playerName> <number>")
                                .hoverEvent(Utils.colorConsole("&eShow info about a specified control of a player."))
                                .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/BControlX info <playerName> <number>"));

                        p.sendMessage(message);
                    }

                }

                if(p.hasPermission("BControlX.Control")){
                    message = Utils.colorConsole("  &d/Control <playerName>")
                            .hoverEvent(Utils.colorConsole("&eControl a player."))
                            .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/Control <playerName>"));

                    p.sendMessage(message);
                }

                if(p.hasPermission("BControlX.Finish")){
                    message = Utils.colorConsole("  &d/Finish <playerName>")
                            .hoverEvent(Utils.colorConsole("&eEnd to control a player."))
                            .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/Finish <playerName>"));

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
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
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
                    instance.getLogger().info(Utils.colorPrefixInternal("Error while loading files."));
                    e.printStackTrace();
                }

                sender.sendMessage(Utils.colorPrefix(Language.RELOAD));
            }else if (args[0].equalsIgnoreCase("Top")){

                if(!sender.hasPermission("BControlX.Top")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.CONTROL_STAFFER_COUNT){
                    sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                    return;
                }

                if(controlUtils.getTop().size() == 0){
                    sender.sendMessage(Utils.colorPrefix(Language.TOP_NO_DATA));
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
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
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
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 2){
            if(args[0].equalsIgnoreCase("top") && args[1].equalsIgnoreCase("delete")){

                    if(!sender.hasPermission("BControlX.Top.Delete")){
                        sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                        return;
                    }

                    if (Language.DBTYPE.equals("MySQL")){

                        instance.getServer().getScheduler().buildTask(instance,() -> {
                            if (mySQL.isEmpty("ControlX_Top")){
                                sender.sendMessage(Utils.colorPrefix(Language.TOP_LIST_EMPTY));
                                return;
                            }

                            mySQL.clearTable("ControlX_Top");
                            sender.sendMessage(Utils.colorPrefix(Language.TOP_LIST_DELETE));
                        }).schedule();
                    }else{

                        if (fileManager.getAmount() == null){
                            sender.sendMessage(Utils.colorPrefix(Language.TOP_LIST_EMPTY));
                            return;
                        }

                        LinkedHashMap<String, Object> amount = fileManager.getAmount();
                        amount.clear();
                        fileManager.getCount().put("amount",amount);
                        try {
                            fileManager.saveCount(fileManager.getCount());
                            fileManager.loadCount();
                            controlUtils.getTop().clear();
                        } catch (IOException e) {
                            instance.getLogger().info(Utils.colorPrefixInternal("Error while saving/loading files."));
                            e.printStackTrace();
                        }

                        sender.sendMessage(Utils.colorPrefix(Language.TOP_LIST_DELETE));
                    }
            }else if (args[0].equalsIgnoreCase("info")){

                if(!sender.hasPermission("BControlX.Info")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.SAVE_CONTROL){
                    sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                    return;
                }

                String name = args[1];

                if (Language.DBTYPE.equals("MySQL")){

                    instance.getServer().getScheduler().buildTask(instance,() -> {

                        if (!mySQL.isPresent("ControlX_History",name)){
                            sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        int num = mySQL.getLastIdWithName("ControlX_History",name);

                        ControlDB control = mySQL.getControllo(name,num);

                        String dateFirst = control.getDateFirst();
                        String dateLast = control.getDateLast();
                        String nameFile = control.getHacker();

                        sendInfo(sender,num,nameFile,dateFirst,dateLast);
                    }).schedule();
                }else{

                    File playerFile = new File(instance.getData().toFile(), "users/" + name.toUpperCase() + ".yml");
                    if (!playerFile.exists()) {
                        sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    InputStream inputStream = null;
                    try {
                        inputStream = new FileInputStream(playerFile);
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                    Yaml yaml = new Yaml();
                    Map<String,Object> file = yaml.load(inputStream);
                    LinkedHashMap<String, Object> controls = (LinkedHashMap<String,Object>)file.get("controls");

                    int num = controls.size();
                    String dateFirst = "Never";
                    String dateLast = "Never";
                    String nameFile = (String)file.get("name");

                    if (num > 0){
                        dateFirst = (String) ((LinkedHashMap<String,Object>)controls.get("1")).get("startDate");
                        dateLast = (String) ((LinkedHashMap<String,Object>)controls.get("" + num)).get("endDate");
                    }

                    sendInfo(sender,num,nameFile,dateFirst,dateLast);

                }

            }else{
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 3){
            if(args[0].equalsIgnoreCase("top")){
                if (args[1].equalsIgnoreCase("get")){

                    if(!sender.hasPermission("BControlX.Top.Get")){
                        sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                        return;
                    }

                    String name = args[2];

                    if (Language.DBTYPE.equals("MySQL")){

                        instance.getServer().getScheduler().buildTask(instance,() ->{

                            if (!mySQL.isPresent("ControlX_Top",name)){
                                sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                                return;
                            }

                            Object amount = mySQL.getControlliStaffer(name);

                            sender.sendMessage(Utils.colorPrefix(Language.TOP_GET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + amount)));
                        }).schedule();
                    }else{
                        Object amount = fileManager.getAmount().get(name);

                        if (!(amount instanceof Number)){
                            sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        sender.sendMessage(Utils.colorPrefix(Language.TOP_GET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + amount)));
                    }
                }else if(args[1].equalsIgnoreCase("reset")){

                    if(!sender.hasPermission("BControlX.Top.Reset")){
                        sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                        return;
                    }

                    if(!Language.CONTROL_STAFFER_COUNT){
                        sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                        return;
                    }

                    String name = args[2];
                    if (Language.DBTYPE.equals("MySQL")) {

                        instance.getServer().getScheduler().buildTask(instance,() -> {
                            if(mySQL.hasNoValue(name,"ControlX_Top")){
                                sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%name%",name).replaceAll("%count%","" + 0)));
                                return;
                            }

                            mySQL.resetValue(name,"ControlX_Top");

                            sender.sendMessage(Utils.colorPrefix(Language.TOP_RESET_PLAYER_AMOUNT.replaceAll("%name%",name)));
                        }).schedule();
                    } else{
                        Object amount = fileManager.getAmount().get(name);

                        if (!(amount instanceof Number)){
                            sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        int amountFile = ((Number) amount).intValue();

                        if (amountFile == 0){
                            sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%name%",name).replaceAll("%count%","" + 0)));
                            return;
                        }

                        LinkedHashMap<String,Object> amountOb = fileManager.getAmount();
                        amountOb.put(name,0);
                        fileManager.getCount().put("amount",amountOb);
                        try {
                            fileManager.saveCount(fileManager.getCount());
                            fileManager.loadCount();
                        } catch (IOException e) {
                            instance.getLogger().info(Utils.colorPrefixInternal("Error while saving/loading files."));
                            e.printStackTrace();
                        }

                        sender.sendMessage(Utils.colorPrefix(Language.TOP_RESET_PLAYER_AMOUNT.replaceAll("%name%",name)));
                    }
                }else{
                    sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
                }
            }else if(args[0].equalsIgnoreCase("info")){

                if(!sender.hasPermission("BControlX.Info.Inspect")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.SAVE_CONTROL){
                    sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                    return;
                }

                String name = args[1];

                if (Language.DBTYPE.equals("MySQL")){

                    instance.getServer().getScheduler().buildTask(instance,() -> {

                        if(!mySQL.isPresent("ControlX_History",name)){
                            sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        String numberS = args[2];

                        if (!Utils.isNumber(numberS)){
                            sender.sendMessage(Utils.colorPrefix(Language.NAN.replaceAll("%string%",numberS)));
                            return;
                        }

                        int number = Integer.parseInt(numberS);

                        if (number <= 0){
                            sender.sendMessage(Utils.colorPrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + number)));
                            return;
                        }

                        int numberDB = mySQL.getLastIdWithName("ControlX_History",name);

                        if (number > numberDB){
                            sender.sendMessage(Utils.colorPrefix(Language.INFO_DATA_WRONG.replaceAll("%name%",name).replaceAll("%count%","" + numberDB)));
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
                    }).schedule();
                }else{

                    File playerFile = new File(instance.getData().toFile(), "users/" + name.toUpperCase() + ".yml");

                    if (!playerFile.exists()) {
                        sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    InputStream inputStream = null;
                    try {
                        inputStream = new FileInputStream(playerFile);
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    }
                    Yaml yaml = new Yaml();
                    Map<String, Object> file = yaml.load(inputStream);

                    String numberS = args[2];

                    if (!Utils.isNumber(numberS)){
                        sender.sendMessage(Utils.colorPrefix(Language.NAN.replaceAll("%string%",numberS)));
                        return;
                    }

                    int number = Integer.parseInt(numberS);

                    if (number <= 0){
                        sender.sendMessage(Utils.colorPrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + number)));
                        return;
                    }

                    Map<String,Object> controls = (LinkedHashMap<String,Object>)file.get("controls");
                    int numberFile = controls.size();
                    String namePlayer = (String) file.get("name");

                    if (number > numberFile){
                        sender.sendMessage(Utils.colorPrefix(Language.INFO_DATA_WRONG.replaceAll("%name%",namePlayer).replaceAll("%count%","" + numberFile)));
                        return;
                    }

                    String staffer = (String) ((LinkedHashMap<String,Object>)controls.get("" + number)).get("staff");
                    String startDate = (String) ((LinkedHashMap<String,Object>)controls.get("" + number)).get("startDate");
                    String endDate = (String) ((LinkedHashMap<String,Object>)controls.get("" + number)).get("endDate");

                    for(String s : Language.INFO_PLAYER_INSPECT){
                        sender.sendMessage(Utils.colorConsole(s.replaceAll("%name%",namePlayer).replaceAll("%num%","" + number).replaceAll("%staffer%",staffer).replaceAll("%data-start%",startDate).replaceAll("%data-end%",endDate)));
                    }
                }

            }else{
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 4){
            if(args[0].equalsIgnoreCase("top") && args[1].equalsIgnoreCase("set")){

                if(!sender.hasPermission("BControlX.Top.Set")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return;
                }

                if(!Language.CONTROL_STAFFER_COUNT){
                    sender.sendMessage(Utils.colorPrefix(Language.DISABLED));
                    return;
                }

                String name = args[2];

                if (Language.DBTYPE.equals("MySQL")){

                    instance.getServer().getScheduler().buildTask(instance,() -> {

                        if (!mySQL.isPresent("ControlX_Top",name)) {
                            sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                            return;
                        }

                        String amountS = args[3];

                        if (!Utils.isNumber(amountS)){
                            sender.sendMessage(Utils.colorPrefix(Language.NAN.replaceAll("%string%",amountS)));
                            return;
                        }

                        BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);
                        BigInteger value = new BigInteger(amountS);

                        if (value.compareTo(maxInt) > 0 || value.intValue() < 0) {
                            sender.sendMessage(Utils.colorPrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + value)));
                            return;
                        }

                        int amount = value.intValue();

                        if (mySQL.getControlliStaffer(name) == amount){
                            sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%count%","" + amount).replaceAll("%name%","" + name)));
                            return;
                        }

                        mySQL.updateValue(name,amount,"ControlX_Top");

                        sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + args[3])));
                    }).schedule();
                }else{
                    Object amountFileObj = fileManager.getAmount().get(name);

                    if (!(amountFileObj instanceof Number)){
                        sender.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_FOUND.replaceAll("%name%",name)));
                        return;
                    }

                    int amountFile = ((Number) amountFileObj).intValue();
                    String amountS = args[3];

                    if (!Utils.isNumber(amountS)){
                        sender.sendMessage(Utils.colorPrefix(Language.NAN.replaceAll("%string%",amountS)));
                        return;
                    }

                    BigInteger maxInt = BigInteger.valueOf(Integer.MAX_VALUE);
                    BigInteger value = new BigInteger(amountS);

                    if (value.compareTo(maxInt) > 0 || value.intValue() < 0) {
                        sender.sendMessage(Utils.colorPrefix(Language.NUMBER_INVALID.replaceAll("%number%","" + value)));
                        return;
                    }

                    int amount = value.intValue();

                    if(amount == amountFile){
                        sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT_ALREADY.replaceAll("%count%","" + amount).replaceAll("%name%","" + name)));
                        return;
                    }

                    LinkedHashMap<String, Object> amountOb = fileManager.getAmount();
                    amountOb.put(name,amount);
                    fileManager.getCount().put("amount",amountOb);
                    try {
                        fileManager.saveCount(fileManager.getCount());
                        fileManager.loadCount();
                    } catch (IOException e) {
                        instance.getLogger().info(Utils.colorPrefixInternal("Error while saving/loading files."));
                        e.printStackTrace();
                    }

                    sender.sendMessage(Utils.colorPrefix(Language.TOP_SET_PLAYER_AMOUNT.replaceAll("%name%",name).replaceAll("%count%","" + args[3])));
                }
            }else{
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else{
            sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
        }
    }

    private void sendInfo(CommandSource sender,int num,String nameFile,String dateFirst,String dateLast){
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
    public List<String> suggest(Invocation invocation) {
        return tabComplete.onTabComplete(invocation.source(),invocation.arguments());
    }

    public void setMySQL(MySQL mySQL) {
        this.mySQL = mySQL;
    }
}
