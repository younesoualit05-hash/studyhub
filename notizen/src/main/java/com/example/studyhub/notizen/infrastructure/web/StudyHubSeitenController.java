package com.example.studyhub.notizen.infrastructure.web;
import com.example.studyhub.notizen.application.NotizService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class StudyHubSeitenController {
    public StudyHubSeitenController(NotizService notizService) {
        this.notizService = notizService;
    }
    private final NotizService notizService;

    @GetMapping("/start")
    public String start(Model model, Principal principal) {
        model.addAttribute("benutzer", principal.getName());
        model.addAttribute("fach", "informatik");
        model.addAttribute("modul", "Programmierpraktikum 2");
        model.addAttribute("notizen", notizService.alleNotizen());
        model.addAttribute("hatNotizen", !notizService.alleNotizen().isEmpty());

        return "startseite";
    }

    @GetMapping("/status")
    @ResponseBody
    public String status() {
        return "StudyHub läuft!";
    }

    @GetMapping("/notizen/neu")
    public String neueNotiz(Model model) {
        NotizForm form = new NotizForm();
        model.addAttribute("notizForm", form);
        return "notiz-formular";
    }

    @PostMapping("/notizen/speichern")
        public String speichern(@Valid @ModelAttribute("notizForm") NotizForm form, BindingResult result) {
        if (result.hasErrors()){
            return "notiz-formular";
        } else { notizService.speichern(form.getTitel(),form.getInhalt());
            return "redirect:/start";
        }

    }

}
