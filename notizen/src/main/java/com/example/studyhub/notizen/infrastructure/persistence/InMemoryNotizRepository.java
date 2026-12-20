package com.example.studyhub.notizen.infrastructure.persistence;

import com.example.studyhub.notizen.domain.Lernnotiz;
import com.example.studyhub.notizen.domain.NotizRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Repository
@SessionScope
public class InMemoryNotizRepository
        implements NotizRepository {

    private final List<Lernnotiz> notizen
            = new ArrayList<>();

    @Override
    public void speichern(Lernnotiz notiz) {
        notizen.add(notiz);
    }

    @Override
    public List<Lernnotiz> alleNotizen() {
        return List.copyOf(notizen);
    }

    @Override
    public void alleLoeschen() {
        notizen.clear();
    }
}