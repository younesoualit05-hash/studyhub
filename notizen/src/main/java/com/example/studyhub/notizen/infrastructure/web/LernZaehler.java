package com.example.studyhub.notizen.infrastructure.web;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class LernZaehler {
    private int zahl = 0;
    public int erhoehen() {
        return ++zahl;
    }
}
