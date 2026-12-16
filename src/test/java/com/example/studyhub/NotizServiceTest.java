package com.example.studyhub;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class NotizServiceTest {
    @Test
    void testSpeichern() {
        NotizService service = new NotizService();
        NotizForm form = new NotizForm();

        form.setTitel("MergeSort");
        service.speichern(form);
        assertEquals(service.alleNotizen().size(), 1);
        assertEquals(service.alleNotizen().get(0).getTitel(),"MergeSort");
    }
}

