package me.davidetw.controlx.common.config.abstraction.object;

import net.kyori.adventure.text.event.ClickEvent;

public final class FastCommand {

    private final String text;
    private final String hoverMessage;
    private final ClickEvent.Action clickAction;
    private final String clickMessage;

    public FastCommand(String text, String hoverMessage, ClickEvent.Action clickAction, String clickMessage) {
        this.text = text;
        this.hoverMessage = hoverMessage;
        this.clickAction = clickAction;
        this.clickMessage = clickMessage;
    }

    public String getHoverMessage() {
        return hoverMessage;
    }

    public ClickEvent.Action getClickAction() {
        return clickAction;
    }

    public String getClickMessage() {
        return clickMessage;
    }

    public String getText() {
        return text;
    }

}
