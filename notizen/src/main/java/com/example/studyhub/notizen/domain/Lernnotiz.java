package com.example.studyhub.notizen.domain;
import java.util.UUID;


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
