package com.example.studyhub.notizen.infrastructure.web;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudyHubController {

    @GetMapping("/studyhub")
    public String startseite() {
        return "Willkommen bei StudyHub";
    }

    @GetMapping("/willkommen")
    public String willkommen(@RequestParam(defaultValue = "Student") String name) {
        return "Willkommen, " + name + "!";
    }

    @PostMapping("/notizen")
    public String speichereNotiz(@RequestParam String titel) {
        return "Notiz erhalten: " + titel;
    }

    @GetMapping("/notizen/{titel}")
    public String findeNotiz(@PathVariable String titel) {
        return "Gesuchte Notiz: " + titel;
    }

    @PostMapping("/notizen/json")
    public String erstelleLernnotiz(@RequestBody Lernnotiz lernnotiz){
        return "Notiz: " + lernnotiz.titel() + "| Fach: " + lernnotiz.fach();
    }
}