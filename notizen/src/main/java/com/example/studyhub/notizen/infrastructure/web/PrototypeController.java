package com.example.studyhub.notizen.infrastructure.web;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrototypeController {
    private final ObjectProvider<LernZaehler> provider;

    public PrototypeController(ObjectProvider<LernZaehler> provider) {
        this.provider = provider;
    }
    @GetMapping("/prototype")
    public String testen() {
        LernZaehler a = provider.getObject();
        LernZaehler b = provider.getObject();
        return a.erhoehen() + "," + a.erhoehen() + ", " + b.erhoehen();
    }

}
