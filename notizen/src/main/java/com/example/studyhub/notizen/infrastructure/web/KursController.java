package com.example.studyhub.notizen.infrastructure.web;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kurse")
public class KursController {

    @GetMapping("/alle")
    public String zeigeKurse(){
        return "Hier sind alle StudyHub kurse";
    }
    @GetMapping("/info")
    public Kurs kursinfo() {
        return new Kurs("Programmieren", 2);
    }
    @PostMapping("/neu")
    public String erstelleKurs(@RequestBody Kurs kurs) {
        return "Neuer Kurs: " + kurs.name();
    }
}
