package com.example.studyhub;

import com.example.studyhub.kurse.api.KursAuskunft;
import com.example.studyhub.notizen.application.BenachrichtigungSender;
import com.example.studyhub.notizen.application.NotizService;
import com.example.studyhub.notizen.domain.NotizRepository;
import com.example.studyhub.notizen.domain.Lernnotiz;
import com.example.studyhub.notizen.infrastructure.persistence.InMemoryNotizRepository;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class NotizServiceTest {

    @Test
    void testSpeichern() {

        NotizRepository repository =
                new InMemoryNotizRepository();

        ApplicationEventPublisher publisher =
                mock(ApplicationEventPublisher.class);
        KursAuskunft kursAuskunft = mock(KursAuskunft.class);

        NotizService service =
                new NotizService(repository, publisher, kursAuskunft);

        service.speichern("MergeSort", "Ein Sortieralgorithmus");

        assertEquals(1, service.alleNotizen().size());

        assertEquals("MergeSort",
                service.alleNotizen().get(0).getTitel());
    }

    @Test
    void alleNotizenLoeschen() {

        NotizRepository repository =
                mock(NotizRepository.class);
        ApplicationEventPublisher publisher =
                mock(ApplicationEventPublisher.class);
        KursAuskunft kursAuskunft = mock(KursAuskunft.class);

        NotizService service =
                new NotizService(repository, publisher, kursAuskunft);

        service.alleLoeschen();

        verify(repository).alleLoeschen();
    }
    @Test
    void testKeineBenachrichtigungBeiUngueltigemTitel() {
        NotizRepository repository = mock(NotizRepository.class);
        ApplicationEventPublisher publisher =
                mock(ApplicationEventPublisher.class);
        KursAuskunft kursAuskunft = mock(KursAuskunft.class);

        NotizService service =
                new NotizService(repository, publisher, kursAuskunft);

        assertThrows(IllegalArgumentException.class,
                () -> service.speichern("", "Sortieralgorithmus"));

        verify(repository, never())
                .speichern(any(Lernnotiz.class));

        verifyNoInteractions(publisher);
    }
    @Test
    void testSpeichernFuerNichtExistierendenKurs() {
        NotizRepository repository = mock(NotizRepository.class);
        ApplicationEventPublisher publisher =
                mock(ApplicationEventPublisher.class);
        KursAuskunft kursAuskunft = mock(KursAuskunft.class);

        NotizService service =
                new NotizService(repository, publisher, kursAuskunft);


        when(kursAuskunft.existiert("Aldat")).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () ->  service.speichernFuerKurs
                ("MergeSort", "Sortieralgorithmus", "Physik"));

        verify(repository, never()).speichern(any(Lernnotiz.class));
        verifyNoInteractions(publisher);

    }
}