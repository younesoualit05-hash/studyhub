package com.example.studyhub.notizen.infrastructure.web;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
@Controller
@SessionAttributes("semester")
public class SessionAttributeController {

    @GetMapping("/semester/setzen")
    @ResponseBody
    public String semesterSetzen(Model model) {
        model.addAttribute("semester",3);
        return "Semester gespeichert!";
    }
    @GetMapping("/semester/lesen")
    public String semesterLesen(Model model) {
       return "Semester: " + model.getAttribute("semester");
    }
    @GetMapping("/semester/entfernen")
    public String semesterEntfernen(SessionStatus status) {
        status.setComplete();
        return "Semester entfernt";
    }
}
