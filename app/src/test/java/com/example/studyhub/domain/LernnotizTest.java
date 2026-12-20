package com.example.studyhub.domain;

import com.example.studyhub.notizen.domain.Lernnotiz;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class LernnotizTest {

    @Test
    void gueltigeLernnotizErstellen() {

        Lernnotiz notiz = new Lernnotiz(
                "MergeSort",
                "Ein Sortieralgorithmus"
        );

        assertEquals("MergeSort", notiz.getTitel());

        assertEquals(
                "Ein Sortieralgorithmus",
                notiz.getInhalt()
        );
    }

    @Test
    void leererTitelNichtErlaubt() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Lernnotiz("", "Test")
        );
    }
    @Test
    void ZuLangerTitelNichtErlaubt() {
     {
         assertThrows(
                 IllegalArgumentException.class,
                 () -> new Lernnotiz("a".repeat(51), "Test"));

        }
    }
    @Test
    void identitaetBleibtGleich() {

        Lernnotiz notiz = new Lernnotiz(
                "MergeSort", "Sortieralgorithmus"
        );

        UUID alteId = notiz.getId();

        notiz.titelAendern("QuickSort");

        assertEquals(alteId, notiz.getId());
        assertEquals("QuickSort", notiz.getTitel());
    }
    @Test
    void unterschiedlicheids(){
        Lernnotiz notiz = new Lernnotiz("MergeSort", "Sortieralgorithmus");
        Lernnotiz notiz1 = new Lernnotiz("MergeSort", "Sortieralgorithmus");
        assertNotEquals(notiz.getId(), notiz1.getId());
    }
    @Test
    void ungueltigeTitelAenderung() {
        Lernnotiz notiz = new Lernnotiz(
                "MergeSort", "Sortieralgorithmus"
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> notiz.titelAendern("")
        );
        assertEquals("MergeSort", notiz.getTitel());
    }

}