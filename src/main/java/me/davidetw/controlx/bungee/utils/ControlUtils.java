package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.MySQL;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.object.ControlTop;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ControlUtils {

    private final ControlXBungee instance;
    private final FileManager fileManager;
    private final MySQL mySQL;

    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private final List<Control> control = new ArrayList<>();
    private final List<ControlTop> top = new ArrayList<>();
    private String time = "";

    public ControlUtils(ControlXBungee instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.mySQL = instance.getMySQL();
    }

    public void calcTop(){
        if (Language.CALC_CONSOLE_LOG){
            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("&7Calculating the top..."));
        }
        top.clear();

        if (Language.DBTYPE.equals("MySQL")){
            ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {
                mySQL.getTop(top);
                if (Language.CALC_CONSOLE_LOG) {
                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("&aTop calculated successfully!"));
                }
            });
        }else{
            List<ControlTop> temp = new ArrayList<>();

            for (String s : fileManager.getCount().getSection("amount").getKeys()){
                ControlTop c = new ControlTop(s,fileManager.getCount().getInt("amount." + s));
                temp.add(c);
            }

            int size = Math.min(temp.size(), 10);

            for(int i = 0; i < size; i++){
                ControlTop c = Collections.max(temp);
                top.add(c);
                temp.remove(c);
            }

            if (Language.CALC_CONSOLE_LOG) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("&aTop calculated successfully!"));
            }
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm");
        LocalDateTime now = LocalDateTime.now();
        time = dtf.format(now);
    }

    public void saveControl(Control c){
        if (Language.DBTYPE.equals("MySQL")){
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            LocalDateTime now = LocalDateTime.now();
            String timeEnd = dtf.format(now);
            String timeStart = c.getDate();

            LocalDateTime tempDateTime = LocalDateTime.from(LocalDateTime.parse(timeStart,dtf));
            long hours = tempDateTime.until(now, ChronoUnit.HOURS);
            tempDateTime = tempDateTime.plusHours(hours);
            long minutes = tempDateTime.until(now,ChronoUnit.MINUTES);

            ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {
                int id = mySQL.getLastIdWithName("ControlX_History", c.getHacker());
                id++;
                mySQL.addControllo(id, c.getHacker(), c.getStaffer(), hours + "h " + minutes + "m", timeStart, timeEnd);
                c.setId(id);
            });
        }else{
            Configuration playerConfig;
            String name = c.getHacker();
            File playerFile = new File(instance.getDataFolder(), "users/" + name .toUpperCase() + ".yml");
            boolean first = false;
            if (!playerFile.exists()) {
                try {
                    playerFile.createNewFile();
                    first = true;
                } catch (IOException e) {
                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while creating file " + name + ".yml."));
                    e.printStackTrace();
                    return;
                }
            }

            try {
                playerConfig = provider.load(playerFile);
            } catch (IOException e) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while loading file " + name + ".yml."));
                e.printStackTrace();
                return;
            }

            if (first){
                playerConfig.set("name",name);
            }

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            LocalDateTime now = LocalDateTime.now();
            String timeEnd = dtf.format(now);
            String timeStart = c.getDate();

            LocalDateTime tempDateTime = LocalDateTime.from(LocalDateTime.parse(timeStart,dtf));
            long hours = tempDateTime.until(now, ChronoUnit.HOURS);
            tempDateTime = tempDateTime.plusHours(hours);
            long minutes = tempDateTime.until(now,ChronoUnit.MINUTES);

            int playerCount = playerConfig.getSection("controls").getKeys().size() + 1;

            playerConfig.set("controls." + playerCount + ".staff",c.getStaffer());
            playerConfig.set("controls." + playerCount + ".duration",hours + "h " + minutes + "m" );
            playerConfig.set("controls." + playerCount + ".endDate",timeEnd);
            playerConfig.set("controls." + playerCount + ".startDate",timeStart);

            try {
                provider.save(playerConfig,playerFile);
            } catch (IOException e) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsoleInternal("Error while saving file " + name + ".yml."));
                e.printStackTrace();
            }

            c.setId(playerCount);
        }
    }

    public Control getControlFromHacker(String hacker){
        for(Control c : this.getControl()){
            if (c.getHacker().equalsIgnoreCase(hacker)){
                return c;
            }
        }
        return null;
    }

    public Control getControlFromStaffer(String staffer){
        for(Control c : this.getControl()){
            if (c.getStaffer().equalsIgnoreCase(staffer)){
                return c;
            }
        }
        return null;
    }

    public List<Control> getControl() { return control; }

    public List<ControlTop> getTop() { return top; }

    public String getTime() { return time; }
}

