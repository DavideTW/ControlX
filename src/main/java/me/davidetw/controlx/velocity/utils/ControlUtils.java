package me.davidetw.controlx.velocity.utils;

import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.MySQL;
import me.davidetw.controlx.velocity.file.FileManager;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.object.Control;
import me.davidetw.controlx.velocity.utils.object.ControlTop;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class ControlUtils {

    private final ControlXVelocity instance;
    private final FileManager fileManager;
    private final MySQL mySQL;

    private final List<Control> control = new ArrayList<>();
    private final List<ControlTop> top = new ArrayList<>();
    private String time = "";

    public ControlUtils(ControlXVelocity instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.mySQL = instance.getMySQL();
    }

    public void calcTop(){
        if (Language.CALC_CONSOLE_LOG){
            instance.getLogger().info(Utils.colorPrefixInternal("&7Calculating the top..."));
        }
        top.clear();

        if (Language.DBTYPE.equals("MySQL")){
            instance.getServer().getScheduler().buildTask(instance,() -> {
                mySQL.getTop(top);
                if (Language.CALC_CONSOLE_LOG){
                    instance.getLogger().info(Utils.colorPrefixInternal("&aTop calculated successfully!"));
                }
            });
        }else{
            List<ControlTop> temp = new ArrayList<>();

            Map<String, Object> count = fileManager.getCount();
            Map<String, Object> amount = (LinkedHashMap<String,Object>)count.get("amount");
            for (String s : amount.keySet()){
                ControlTop c = new ControlTop(s,(int)amount.get(s));
                temp.add(c);
            }

            int size = Math.min(temp.size(), 10);

            for(int i = 0; i < size; i++){
                ControlTop c = Collections.max(temp);
                top.add(c);
                temp.remove(c);
            }

            if (Language.CALC_CONSOLE_LOG){
                instance.getLogger().info(Utils.colorPrefixInternal("&aTop calculated successfully!"));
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

            instance.getServer().getScheduler().buildTask(instance,() -> {
                int id = mySQL.getLastIdWithName("ControlX_History", c.getHacker());
                id++;
                mySQL.addControllo(id, c.getHacker(), c.getStaffer(), hours + "h " + minutes + "m", timeStart, timeEnd);
                c.setId(id);
            }).schedule();
        }else{
            String name = c.getHacker();
            File playerFile = new File(instance.getData().toFile(), "users/" + name.toUpperCase() + ".yml");
            boolean first = false;

            if (!playerFile.exists()) {
                try {
                    playerFile.createNewFile();
                    first = true;
                } catch (IOException e) {
                    instance.getLogger().info(Utils.colorPrefixInternal("Error while creating file " + name + ".yml."));
                    e.printStackTrace();
                    return;
                }
            }

            InputStream inputStream = null;
            try {
                inputStream = new FileInputStream(playerFile);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            Yaml yaml = new Yaml();
            Map<String, Object> file = yaml.load(inputStream);

            if (first){
                file = new LinkedHashMap<>();

                file.put("name",name);
            }

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
            LocalDateTime now = LocalDateTime.now();
            String timeEnd = dtf.format(now);
            String timeStart = c.getDate();

            LocalDateTime tempDateTime = LocalDateTime.from(LocalDateTime.parse(timeStart,dtf));
            long hours = tempDateTime.until(now, ChronoUnit.HOURS);
            tempDateTime = tempDateTime.plusHours(hours);
            long minutes = tempDateTime.until(now,ChronoUnit.MINUTES);

            Map<String, Object> controls = (file.containsKey("controls")) ? ((LinkedHashMap<String,Object>)file.get("controls")) : new LinkedHashMap<>();

            int playerCount = controls.size() + 1;
            Map<String, Object> playerControl = new LinkedHashMap<>();

            playerControl.put("staff",c.getStaffer());
            playerControl.put("duration",hours + "h " + minutes + "m" );
            playerControl.put("endDate",timeEnd);
            playerControl.put("startDate",timeStart);

            controls.put("" + playerCount,playerControl);
            file.put("controls",controls);

            yaml = new Yaml();
            PrintWriter writer = null;
            try {
                writer = new PrintWriter(playerFile);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            yaml.dump(file, writer);

            c.setId(playerCount);
        }
    }

    public void addCountControl(Player staff){
        Map<String,Object> amount = fileManager.getAmount();
        if (amount == null){
            amount = new LinkedHashMap<>();
        }
        if (amount.containsKey(staff.getUsername())){
            amount.put(staff.getUsername(),(int)amount.get(staff.getUsername()) + 1);
        }else{
            amount.put(staff.getUsername(), 1);
        }
        fileManager.getCount().put("amount",amount);
        try {
            fileManager.saveCount(fileManager.getCount());
            fileManager.loadCount();
        } catch (IOException ex) {
            instance.getLogger().info(Utils.colorPrefixInternal("Error while saving/loading files"));
            ex.printStackTrace();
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

