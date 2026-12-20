package com.example.studyhub.notizen.infrastructure.web;

public class StudyHubLernen {
    public void lerneJava() {
        System.out.println("Ich lerne Java!");
    }
    public void lerneHTML() {
        System.out.println("Ich kann HTML!");
    }
    public void zeigeNotiz(String titel,String fach) {
        System.out.println("Lernnotiz: " + titel);
        System.out.println("Fach: " + fach);
    }
    public String gibNotizTitel() {
        return "Spring Boot Grundlagen";
    }
    public String erstelleNotizText(String titel) {
        return "Lernnotiz: " + titel;
    }
    public static void main(String[] args) {
        StudyHubLernen lernen = new StudyHubLernen();
        lernen.lerneJava();
        lernen.lerneHTML();
        lernen.zeigeNotiz("SelectionSort","ALDAT");
        lernen.zeigeNotiz("HTML-Formulare","PP2");
        String titel = lernen.gibNotizTitel();
        System.out.println(titel);
        String notiz = lernen.erstelleNotizText("Java");
        System.out.println(notiz);

    }
}
