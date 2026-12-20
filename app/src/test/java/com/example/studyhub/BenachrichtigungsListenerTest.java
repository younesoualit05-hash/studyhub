package com.example.studyhub;

import com.example.studyhub.notizen.application.BenachrichtigungSender;
import com.example.studyhub.notizen.application.events.BenachrichtigungsListener;
import com.example.studyhub.notizen.application.events.NotizErstellt;

import org.junit.jupiter.api.Test;
import java.util.UUID;

import static org.mockito.Mockito.*;

class BenachrichtigungsListenerTest {

    @Test
    void testBenachrichtigung() {

        BenachrichtigungSender sender =
                mock(BenachrichtigungSender.class);

        BenachrichtigungsListener listener =
                new BenachrichtigungsListener(sender);

        NotizErstellt event =
                new NotizErstellt(
                        UUID.randomUUID(),
                        "MergeSort"
                );

        listener.beiNotizErstellt(event);

        verify(sender).senden("Neue Lernnotiz: MergeSort");
    }
}