package com.example.studyhub;
import com.example.studyhub.notizen.infrastructure.security.SecurityConfig;
import com.example.studyhub.notizen.infrastructure.web.StudyHubController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.Test;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@WebMvcTest(StudyHubController.class)
@Import(SecurityConfig.class)
public class StudyHubControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testWillkommen() throws Exception{
            mockMvc.perform(get("/willkommen").param("name","Younes"))
                    .andExpect(status().isOk()).andExpect(content().string("Willkommen, Younes!"));
    }
    @Test
    @WithMockUser(roles = "STUDENT")
    void testNotizErstellen() throws Exception {
        mockMvc.perform(post("/notizen")
                        .with(csrf())
                        .param("titel", "MergeSort")
                        .param("inhalt", "Ein Sortieralgorithmus"))
                .andExpect(status().isOk());
    }

}
