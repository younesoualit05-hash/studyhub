package com.example.studyhub;

import jakarta.validation.constraints.NotBlank;


public class NotizForm {

    @NotBlank(message = "Bitte gib einen titel ein")
    private String titel;

    private String inhalt;

    public String getTitel() { return this.titel;}
    public String getInhalt(){return this.inhalt;}
    public void setTitel(String titel){this.titel = titel;}
    public void setInhalt(String inhalt) {this.inhalt = inhalt;}
}