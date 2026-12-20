package com.example.studyhub.domain;

import com.example.studyhub.notizen.domain.NotizTitel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotizTitelTest {

    @Test
    void gleicheWerteSindGleich() {

        NotizTitel a = new NotizTitel("MergeSort");
        NotizTitel b = new NotizTitel("MergeSort");

        assertEquals(a, b);
    }

    @Test
    void leererTitelNichtErlaubt() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new NotizTitel("")
        );
    }
}