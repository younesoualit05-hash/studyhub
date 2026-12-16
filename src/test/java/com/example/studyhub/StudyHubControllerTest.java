package com.example.studyhub;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@WebMvcTest(StudyHubController.class)
public class StudyHubControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testWillkommen() throws Exception{
            mockMvc.perform(get("/willkommen").param("name","Younes"))
                    .andExpect(status().isOk()).andExpect(content().string("Willkommen, Younes!"));
    }
    @Test
    void testNotizErstellen() throws Exception {
        mockMvc.perform(post("/notizen").param("titel","MergeSort")
                .param("inhalt", "Ein Sortieralgorithmus")).andExpect(status().isOk());

    }

}
