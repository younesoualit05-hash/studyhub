package com.example.studyhub.notizen.infrastructure.web;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SessionController {
    @GetMapping("/session/fach")
    public String fachSpeichern(HttpSession session) {
        session.setAttribute("fach","informatik");
        return "Fach in Session gespeichert";
    }
    @GetMapping("/session/fach/lesen")
    public String fachLesen(HttpSession session) {
        String fach = (String) session.getAttribute("fach");
        if(fach == null) { return "Kein Fach angegeben";
        }
        return "Dein Fach: " + fach;
    }
    @GetMapping("session/fach/entfernen")
    public String fachEntfernen(HttpSession session) {
        session.removeAttribute("fach");
        return "Fach wurde entfernt!";
    }
     @GetMapping("/session/beenden")
    public String sessionBeenden(HttpSession session) {
        session.invalidate();
        return "Session beendet";
     }
}
