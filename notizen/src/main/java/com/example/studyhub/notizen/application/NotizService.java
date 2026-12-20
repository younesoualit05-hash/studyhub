package com.example.studyhub.notizen.application;
import com.example.studyhub.kurse.api.KursAuskunft;
import com.example.studyhub.notizen.domain.Lernnotiz;
import org.springframework.stereotype.Service;
import com.example.studyhub.notizen.domain.NotizRepository;
import java.util.List;
import com.example.studyhub.notizen.application.events.NotizErstellt;
import org.springframework.context.ApplicationEventPublisher;
@Service
public class NotizService {

    private final NotizRepository repository;
    private final ApplicationEventPublisher publisher;
    private final KursAuskunft kursAuskunft;

    public NotizService(
            NotizRepository repository,
            ApplicationEventPublisher publisher,
            KursAuskunft kursAuskunft) {

        this.repository = repository;
        this.publisher = publisher;
        this.kursAuskunft = kursAuskunft;
    }
    public void speichern(String titel, String inhalt) {

        Lernnotiz notiz = new Lernnotiz(titel, inhalt);

        repository.speichern(notiz);

        publisher.publishEvent(
                new NotizErstellt(
                        notiz.getId(),
                        notiz.getTitel()
                )
        );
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

    public void speichernFuerKurs(
            String titel,
            String inhalt,
            String kursName) {

        if (!kursAuskunft.existiert(kursName)){
            throw new IllegalArgumentException("Kurs name " + kursName + " existiert nicht");
        }
        speichern(titel, inhalt);
    }
}