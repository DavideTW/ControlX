package me.davidetw.controlx.velocity.commands;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.file.Language;
import me.davidetw.controlx.velocity.utils.ControlUtils;
import me.davidetw.controlx.velocity.utils.Utils;
import me.davidetw.controlx.velocity.utils.object.Control;
import me.davidetw.controlx.velocity.utils.object.SpecialMessage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.title.Title;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class ControlCommand implements SimpleCommand {

    private final ControlXVelocity instance;
    private final ControlUtils controlUtils;
    private final DateTimeFormatter dtf;

    public ControlCommand(ControlXVelocity instance) {
        this.instance = instance;
        this.controlUtils = instance.getControlUtils();
        dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    }

    @Override
    public void execute(Invocation invocation) {

        CommandSource sender = invocation.source();
        String[] args = invocation.arguments();

        if (!sender.hasPermission("BControlX.Control")) {
            sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
            return;
        }

        if (!(sender instanceof Player)) {
            sender.sendMessage(Utils.colorPrefix(Language.ONLY_PLAYER));
            return;
        }

        Player p = (Player) sender;

        if (args.length != 1) {
            Component message = Utils.colorPrefix(Language.CONTROL_USAGE).
                    clickEvent(ClickEvent.clickEvent(ClickEvent.Action.SUGGEST_COMMAND,"/Control <playerName>"));

            p.sendMessage(message);
            return;
        }

        if (Language.SERVER.equals("DEFAULT")) {
            sender.sendMessage(Utils.colorPrefix(Language.SERVER_NOT_SET));
            return;
        }

        Optional<RegisteredServer> serverInfo = instance.getServer().getServer(Language.SERVER);

        if (!serverInfo.isPresent()) {
            p.sendMessage(Utils.colorPrefix(Language.SERVER_NULL));
            return;
        }

        RegisteredServer server = serverInfo.get();

        try {
            server.ping().get();
        } catch (InterruptedException | ExecutionException e) {
            p.sendMessage(Utils.colorPrefix(Language.SERVER_OFFLINE));
            return;
        }

        String name = args[0];
        Optional <Player> hackerOptional = instance.getServer().getPlayer(name);

        if (!hackerOptional.isPresent()) {
            p.sendMessage(Utils.colorPrefix(Language.PLAYER_NOT_EXIST.replaceAll("%hacker%", name)));
            return;
        }

        Player hacker = hackerOptional.get();

        if (name.equalsIgnoreCase(p.getUsername())) {
            p.sendMessage(Utils.colorPrefix(Language.CANNOT_CONTROL_YOURSELF));
            return;
        }

        if (hacker.hasPermission("ControlX.Control.Exempt")) {
            p.sendMessage(Utils.colorPrefix(Language.PLAYER_EXEMPT.replaceAll("%hacker%", name)));
            return;
        }

        if (controlUtils.getControlFromHacker(name) != null) {
            p.sendMessage(Utils.colorPrefix(Language.PLAYER_ALREADY_IN_CONTROL.replaceAll("%hacker%", name)));
            return;
        }

        Control control = controlUtils.getControlFromStaffer(p.getUsername());
        if (control != null) {
            p.sendMessage(Utils.colorPrefix(Language.ONLY_ONE_CONTROL.replaceAll("%hacker%", control.getHacker())));
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        String time = dtf.format(now);

        Control c = new Control(p.getUsername(), p.getCurrentServer().get().getServerInfo().getName(), hacker.getUsername(), hacker.getCurrentServer().get().getServerInfo().getName(), time);
        controlUtils.getControl().add(c);

        if (!p.getCurrentServer().get().getServerInfo().equals(server.getServerInfo())) {
            p.createConnectionRequest(server).connect();
        }

        if (!hacker.getCurrentServer().get().getServerInfo().equals(server.getServerInfo())) {
           hacker.createConnectionRequest(server).connect();
        }

        sendMessages(p, hacker.getUsername());

        if (Language.TITLE_ENABLED && Language.SUBTITLE_ENABLED) {
            Title.Times times = Title.Times.of(Duration.of(Language.TITLE_FADE_IN/20, ChronoUnit.SECONDS),Duration.of(Language.TITLE_STAY/20, ChronoUnit.SECONDS),Duration.of(Language.TITLE_FADE_OUT/20, ChronoUnit.SECONDS));
            hacker.showTitle(Title.title(Utils.colorConsole(Language.TITLE),Utils.colorConsole(Language.SUBTITLE),times));
        }

        for (Player q : instance.getServer().getAllPlayers()) {
            if (q.hasPermission("BControlX.Control.Notify")) {
                q.sendMessage(Utils.colorPrefix(Language.CONTROLLING.replaceAll("%hacker%", name).replaceAll("%staff%", p.getUsername())));
            }
        }

        instance.getLogger().info(Utils.colorPrefixConsole(Language.CONTROLLING.replaceAll("%hacker%", name).replaceAll("%staff%", p.getUsername())));

        instance.getServer().getScheduler().buildTask(instance, () -> {
            Utils.sendToBukkit("controlx:control", server,p.getUsername() + ":" + hacker.getUsername());
        })
        .delay(500, TimeUnit.MILLISECONDS)
        .schedule();

    }

    @Override
    public List<String> suggest(Invocation invocation) {
        if (invocation.source() instanceof Player && invocation.source().hasPermission("BControlX.Control")) {
            List<String> suggestion = new ArrayList<>();
            for (Player p : instance.getServer().getAllPlayers()) {
                if (!p.hasPermission("BControlX.Control.Exempt")) {
                    suggestion.add(p.getUsername());
                }
            }
            if (invocation.arguments().length > 0){
                suggestion.removeIf(s -> !s.toLowerCase().startsWith(invocation.arguments()[0].toLowerCase()));
            }
            return suggestion;
        }
        return new ArrayList<>();
    }

    public void sendMessages(Player player, String target){
        player.sendMessage(Utils.colorPrefix(Language.CONTROLLING_INFO_MESSAGE
                .replace("%hacker%",target)));

        Component finalText = Component.text("");
        for(SpecialMessage specialMessage : Language.CONTROLLING_INFO_SPECIAL_MESSAGES){

            Component message = Component.text(Utils.color(specialMessage.getText()));

            message = message.hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, Component.text(Utils.color(specialMessage.getHoverMessage()))));
            message = message.clickEvent(ClickEvent.clickEvent(specialMessage.getClickAction(), specialMessage.getClickMessage()
                    .replace("%hacker%",target)));

            finalText = finalText.append(message);
            finalText = finalText.append(Component.text(" "));
        }
        player.sendMessage(finalText);
    }
}
