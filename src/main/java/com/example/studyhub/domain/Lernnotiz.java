package com.example.studyhub.domain;
import java.util.UUID;

import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;




public class Lernnotiz {

    private final UUID id;
    private NotizTitel titel;
    private String inhalt;

    public Lernnotiz(String titel, String inhalt) {
       this.id = UUID.randomUUID();
       this.titel = new NotizTitel(titel);
       this.inhalt = inhalt;


    }
    public void titelAendern(String neuerTitel) {
        this.titel = new NotizTitel(neuerTitel);
    }

    public String getTitel() {
        return titel.wert();
    }

    public String getInhalt() {
        return inhalt;
    }
    public UUID getId() {
        return id;
    }


}
