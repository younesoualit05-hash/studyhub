package com.example.studyhub.infrastructure.BenachrichtigungSender
;

import com.example.studyhub.application.BenachrichtigungSender;
import org.springframework.stereotype.Component;

@Component
public class KonsolenBenachrichtigungSender
        implements BenachrichtigungSender {

    @Override
    public void senden(String nachricht) {
        System.out.println(nachricht);
    }
}