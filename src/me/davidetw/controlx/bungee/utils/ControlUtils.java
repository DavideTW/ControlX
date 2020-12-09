package me.davidetw.controlx.bungee.utils;

import java.util.ArrayList;
import java.util.List;

public class ControlUtils {

    private final List<Control> control = new ArrayList<>();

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
}

