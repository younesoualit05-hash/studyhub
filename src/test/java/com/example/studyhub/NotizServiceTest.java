package com.example.studyhub;

import com.example.studyhub.application.BenachrichtigungSender;
import com.example.studyhub.application.NotizService;
import com.example.studyhub.domain.NotizRepository;
import com.example.studyhub.infrastructure.persistence.InMemoryNotizRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class NotizServiceTest {

    @Test
    void testSpeichern() {

        NotizRepository notizRepository =
                new InMemoryNotizRepository();

        BenachrichtigungSender sender =
                mock(BenachrichtigungSender.class);

        NotizService service =
                new NotizService(notizRepository, sender);

        service.speichern("MergeSort", "Ein Sortieralgorithmus");

        assertEquals(1, service.alleNotizen().size());

        assertEquals("MergeSort",
                service.alleNotizen().get(0).getTitel());
    }

    @Test
    void alleNotizenLoeschen() {

        NotizRepository notizRepository =
                mock(NotizRepository.class);
        BenachrichtigungSender sender = mock(BenachrichtigungSender.class);
        NotizService service =
                new NotizService(notizRepository,sender);

        service.alleLoeschen();

        verify(notizRepository).alleLoeschen();
    }
    @Test
    void testKeineBenachrichtigungBeiUngueltigemTitel() {
        NotizRepository notizRepository = mock(NotizRepository.class);
        BenachrichtigungSender sender = mock(BenachrichtigungSender.class);
        NotizService service =
                new NotizService(notizRepository,sender);

        assertThrows(IllegalArgumentException.class,
                () -> service.speichern("", "Sortieralgorithmus"));

        verify(notizRepository, never())
                .speichern(any(com.example.studyhub.domain.Lernnotiz.class));
        verify(sender, never())
                .senden(anyString());
    }
}