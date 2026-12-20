package com.example.studyhub.notizen.infrastructure.benachrichtigung
;

import com.example.studyhub.notizen.application.BenachrichtigungSender;
import org.springframework.stereotype.Component;

@Component
public class KonsolenBenachrichtigungSender
        implements BenachrichtigungSender {

    @Override
    public void senden(String nachricht) {
        System.out.println(nachricht);
    }
}