package com.example.studyhub.kurse.application;

import com.example.studyhub.kurse.api.KursAuskunft;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KursService implements KursAuskunft {

    private final List<String> kurse = List.of(
            "Propra2",
            "Aldat",
            "Mafi3"
    );

    @Override
    public boolean existiert(String kursName) {
        return kurse.contains(kursName);
    }
}
