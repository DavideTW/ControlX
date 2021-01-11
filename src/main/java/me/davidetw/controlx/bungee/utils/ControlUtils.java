package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.file.FileManager;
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
import java.util.List;

public class ControlUtils {

    private final ControlXBungee instance;
    private final FileManager fileManager;
    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private final List<Control> control = new ArrayList<>();
    private final List<ControlTop> top = new ArrayList<>();
    private String time = "";

    public ControlUtils(ControlXBungee instance, FileManager fileManager) {
        this.instance = instance;
        this.fileManager = fileManager;
    }

    public ControlTop getMax(List<ControlTop> lista){
        double max = 0.0;
        ControlTop controlTop = null;
        for (ControlTop g : lista){
            if (g.getnControlli() > max){
                max = g.getnControlli();
                controlTop = g;
            }
        }
        return controlTop;
    }

    public void calcTop(){
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&7Sto calcolando la top..."));
        top.clear();
        List<ControlTop> temp = new ArrayList<>();

        for (String s : fileManager.getCount().getSection("amount").getKeys()){
            ControlTop c = new ControlTop(s,fileManager.getCount().getInt("amount." + s));
            temp.add(c);
        }

        for(int i = 0; i < 10; i++){
            ControlTop c = this.getMax(temp);
            if (c != null){
                top.add(c);
                temp.remove(c);
            }
        }

        final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm");
        final LocalDateTime now = LocalDateTime.now();
        time = dtf.format(now);

        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&aTop calcolata con successo!"));
    }

    public void saveControl(Control c){
        Configuration playerConfig;
        String name = c.getHacker();
        File playerFile = new File(instance.getDataFolder(), "users/" + name .toUpperCase() + ".yml");
        boolean first = false;
        if (!playerFile.exists()) {
            try {
                playerFile.createNewFile();
                first = true;
            } catch (IOException e) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel creare il file " + name + ".yml."));
                e.printStackTrace();
                return;
            }
        }

        try {
            playerConfig = provider.load(playerFile);
        } catch (IOException e) {
            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + name + ".yml."));
            e.printStackTrace();
            return;
        }

        if (first){
            playerConfig.set("name",name);
        }

        final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        final LocalDateTime now = LocalDateTime.now();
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
            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel salvare il file " + name + ".yml."));
            e.printStackTrace();
        }
    }

    public Control getControlFromHacker(String hacker){
        for(Control c : this.getControl()){
            if (c.getHacker().equals(hacker)){
                return c;
            }
        }
        return null;
    }

    public Control getControlFromStaffer(String staffer){
        for(Control c : this.getControl()){
            if (c.getStaffer().equals(staffer)){
                return c;
            }
        }
        return null;
    }

    public List<Control> getControl() { return control; }

    public List<ControlTop> getTop() { return top; }

    public String getTime() { return time; }
}

