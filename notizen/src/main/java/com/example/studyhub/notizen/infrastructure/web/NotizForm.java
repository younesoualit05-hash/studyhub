package com.example.studyhub.notizen.infrastructure.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class NotizForm {

    @NotBlank(message = "Bitte gib einen Titel ein")
    @Size(max = 50, message = "Maximal 50 Zeichen erlaubt")
    private String titel;

    private String inhalt;

    public String getTitel() { return this.titel;}
    public String getInhalt(){return this.inhalt;}
    public void setTitel(String titel){this.titel = titel;}
    public void setInhalt(String inhalt) {this.inhalt = inhalt;}
}