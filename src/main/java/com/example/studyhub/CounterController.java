package com.example.studyhub;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.RequestScope;
import org.springframework.web.context.annotation.SessionScope;

@RestController
@SessionScope
public class CounterController {
    private int zaehler = 0;

    @GetMapping("/zaehler")
    public String zaehlen() {
        zaehler++;
        return "Zähler: " + zaehler;

    }


}
