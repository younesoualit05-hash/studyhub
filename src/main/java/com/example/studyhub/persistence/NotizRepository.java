package com.example.studyhub.persistence;

import com.example.studyhub.domain.Lernnotiz;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Repository
@SessionScope
public class NotizRepository {

    private final List<Lernnotiz> notizen =
            new ArrayList<>();

    public void speichern(Lernnotiz notiz) {
        notizen.add(notiz);
    }

    public List<Lernnotiz> alleNotizen() {
        return List.copyOf(notizen);
    }
}