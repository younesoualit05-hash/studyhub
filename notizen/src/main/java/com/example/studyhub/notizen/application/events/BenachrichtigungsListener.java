package com.example.studyhub.notizen.application.events;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import com.example.studyhub.notizen.application.BenachrichtigungSender;

@Component
public class BenachrichtigungsListener {

    private final BenachrichtigungSender sender;

    public BenachrichtigungsListener(
            BenachrichtigungSender sender) {
        this.sender = sender;
    }

    @EventListener
    public void beiNotizErstellt(NotizErstellt event) {
        sender.senden("Neue Lernnotiz: " + event.titel());
    }
}