package me.davidetw.controlx.bungee.utils;

import java.util.ArrayList;
import java.util.List;

public class ControlUtils {

    private final List<Control> control;

    public ControlUtils(){
        control = new ArrayList<>();
    }

    public Control getControlFromName(String hacker){
        for(Control c : this.getControl()){
            if (c.getHacker().equals(hacker)){
                return c;
            }
        }
        return null;
    }

    public List<Control> getControl() { return control; }
}

