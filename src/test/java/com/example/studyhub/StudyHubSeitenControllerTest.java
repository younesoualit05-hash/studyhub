package com.example.studyhub;
import static org.springframework.security.test.web.servlet
        .request.SecurityMockMvcRequestPostProcessors.csrf;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;
@WebMvcTest(StudyHubSeitenController.class)
public class StudyHubSeitenControllerTest {
    @MockitoBean
    private NotizService notizService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testNotizSpeichern() throws Exception {
        ArgumentCaptor<NotizForm> captor = ArgumentCaptor.forClass(NotizForm.class);

        mockMvc.perform(post("/notizen/speichern").param("titel", "MergeSort").
                param("inhalt","Ein Sortieralgorithmus")).andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/start"));

        verify(notizService).speichern(captor.capture());
        NotizForm gespeicherteNotiz = captor.getValue();
        assertEquals("MergeSort", gespeicherteNotiz.getTitel());
        assertEquals("Ein Sortieralgorithmus", gespeicherteNotiz.getInhalt());
    }
    @Test
    void testNotizOhneTitel() throws Exception {
        mockMvc.perform(post("/notizen/speichern").param("titel", "").
                param("inhalt","Ein Sortieralgorithmus")).andExpect(status().isOk())
                .andExpect(view().name("notiz-formular"))
                .andExpect(model().attributeHasFieldErrors("notizForm","titel"));
        verify(notizService, never()).speichern(any(NotizForm.class));

    }
}
