package com.example.studyhub.notizen.infrastructure.web;


import com.example.studyhub.notizen.application.NotizService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatistikController {

    private final NotizService notizService;

    public StatistikController(NotizService notizService) {
        this.notizService = notizService;
    }

    @GetMapping("/statistik")
    public String statistik() {

        int anzahl = notizService.anzahlNotizen();

        return "Anzahl deiner Lernnotizen: " + anzahl;
    }
    @GetMapping("/statistik/leer")
    public String statistikanzeige() {

        if (notizService.hatNotizen()) {
            return "Du hast bereits Lernnotizen.";
        } else {
            return "Du hast noch keine Lernnotizen.";
        }
    }
}