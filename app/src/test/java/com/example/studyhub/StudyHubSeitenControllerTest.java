package com.example.studyhub;
import static org.springframework.security.test.web.servlet
        .request.SecurityMockMvcRequestPostProcessors.csrf;

import com.example.studyhub.notizen.application.NotizService;
import com.example.studyhub.notizen.infrastructure.security.SecurityConfig;
import com.example.studyhub.notizen.infrastructure.web.StudyHubSeitenController;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.mockito.Mockito.*;

@WebMvcTest(StudyHubSeitenController.class)
@Import(SecurityConfig.class)
@WithMockUser(roles = "STUDENT")
public class StudyHubSeitenControllerTest {
    @MockitoBean
    private NotizService notizService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "STUDENT")
    void testNotizSpeichern() throws Exception {
        mockMvc.perform(post("/notizen/speichern")
                        .with(csrf())
                        .param("titel", "MergeSort")
                        .param("inhalt", "Ein Sortieralgorithmus"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/start"));

        verify(notizService).speichern(
                "MergeSort",
                "Ein Sortieralgorithmus"
        );
    }
    @Test
    void testNotizOhneTitel() throws Exception {
        mockMvc.perform(post("/notizen/speichern").with(csrf()).param("titel", "").
                param("inhalt","Ein Sortieralgorithmus")).andExpect(status().isOk())
                .andExpect(view().name("notiz-formular"))
                .andExpect(model().attributeHasFieldErrors("notizForm","titel"));
        verify(notizService, never()).speichern(anyString(), anyString());

    }
}
