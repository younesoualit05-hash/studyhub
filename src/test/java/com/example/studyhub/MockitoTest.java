package com.example.studyhub;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MockitoTest {

    @Test
    void testMockListe() {
        List<String> liste = mock(List.class);
        when(liste.size()).thenReturn(5);
        assertEquals(5,liste.size());
    }
    @Test
    void testMockAufruf() {
        List<String> liste = mock(List.class);
        liste.add("Java");
        verify(liste).add("Java");

    }
    @Test
    void testMehrereAufrufe() {
        List<String> liste = mock(List.class);
        liste.add("MergeSort");
        liste.add("MergeSort");
        liste.add("MergeSort");
        liste.add("Java");
        verify(liste, times(3)).add("MergeSort");
        verify(liste, never()).add("Python");
    }
}
