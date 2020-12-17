package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.object.Control;
import me.davidetw.controlx.bungee.utils.object.ControlTop;
import net.md_5.bungee.BungeeCord;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ControlUtils {

    private final FileManager fileManager;

    private final List<Control> control = new ArrayList<>();
    private final List<ControlTop> top = new ArrayList<>();
    private String time = "";

    public ControlUtils(FileManager fileManager) {
        this.fileManager = fileManager;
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
        BungeeCord.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&7Sto calcolando la top..."));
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

        BungeeCord.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&aTop calcolata con successo!"));
    }

    public List<Control> getControl() { return control; }

    public List<ControlTop> getTop() { return top; }

    public String getTime() { return time; }
}

