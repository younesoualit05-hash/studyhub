package com.example.studyhub;

import com.example.studyhub.domain.Lernnotiz;
import com.example.studyhub.persistence.NotizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotizService {

    private final NotizRepository repository;

    public NotizService(NotizRepository repository) {
        this.repository = repository;
    }

    public void speichern(NotizForm form) {

        Lernnotiz notiz = new Lernnotiz(
                form.getTitel(),
                form.getInhalt()
        );

        repository.speichern(notiz);
    }

    public List<Lernnotiz> alleNotizen() {
        return repository.alleNotizen();
    }

    public int anzahlNotizen() {
        return repository.alleNotizen().size();
    }

    public boolean hatNotizen() {
        return !repository.alleNotizen().isEmpty();
    }
        public void alleloeschen() {
            alleNotizen().clear();
        }
}