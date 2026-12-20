package com.example.studyhub;
import com.example.studyhub.notizen.infrastructure.web.NotizForm;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NotizFormTest {
    @Test
    void testTitel() {
        NotizForm form = new NotizForm();
        form.setTitel("MergeSort");
        assertEquals("MergeSort",form.getTitel());
    }
    @Test
    void testLeereNotiz() {
        NotizForm form = new NotizForm();
        assertNull(form.getTitel());
        assertNull(form.getInhalt());
    }
    @Test
    void testUngueltigeZahl() {
        assertThrows(NumberFormatException.class, () -> {Integer.parseInt("Studyhub");}
        );
    }
    @Test
    void testFehlermeldung() {
        NumberFormatException fehler =  assertThrows(NumberFormatException.class, () -> {Integer.parseInt("Hallo");}
        );
        assertTrue(fehler.getMessage().contains("Hallo"));
        }
}
