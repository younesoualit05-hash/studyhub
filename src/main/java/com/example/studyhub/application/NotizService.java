package com.example.studyhub.application;
import com.example.studyhub.domain.Lernnotiz;
import org.springframework.stereotype.Service;
import com.example.studyhub.domain.NotizRepository;
import java.util.List;

@Service
public class NotizService {

    private final NotizRepository repository;
    private final BenachrichtigungSender sender;

    public NotizService(NotizRepository repository,BenachrichtigungSender sender) {
        this.repository = repository;
        this.sender = sender;
    }

    public void speichern(String titel, String inhalt) {

        Lernnotiz notiz = new Lernnotiz(titel, inhalt);

        repository.speichern(notiz);

        sender.senden("Neue Lernnotiz: " + titel);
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

    public void alleLoeschen() {
        repository.alleLoeschen();
    }
}