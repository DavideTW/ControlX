package me.davidetw.controlx.velocity.utils.object;

import net.kyori.adventure.text.event.ClickEvent;

public class SpecialMessage {

    private final String text;
    private final String hoverMessage;
    private final ClickEvent.Action clickAction;
    private final String clickMessage;

    public SpecialMessage(String text, String hoverMessage, ClickEvent.Action clickAction, String clickMessage) {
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
