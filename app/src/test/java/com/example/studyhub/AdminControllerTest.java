package com.example.studyhub;
import com.example.studyhub.notizen.infrastructure.security.SecurityConfig;
import com.example.studyhub.notizen.application.NotizService;
import com.example.studyhub.notizen.infrastructure.web.AdminController;
import com.example.studyhub.notizen.infrastructure.web.StudyHubSeitenController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.security.test.context.support.WithMockUser;

@WebMvcTest({AdminController.class, StudyHubSeitenController.class})
@Import(SecurityConfig.class)
class AdminControllerTest {

    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    private NotizService notizService;
    @Test
    void testOhneAnmeldung() throws Exception {

        mockMvc.perform(get("/admin"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithMockUser(username = "younes", roles = "STUDENT")
    void testStudentKeinAdminZugriff() throws Exception {

        mockMvc.perform(get("/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username="admin", roles="ADMIN")
    void testAdminZugriff() throws Exception  {
        mockMvc.perform(get("/admin")).andExpect(status().isOk())
                .andExpect(content().string("Willkommen im Admin-Bereich!"));
    }
    @Test
    void testAdminZugriff2() throws Exception {

        mockMvc.perform(get("/admin")
                        .with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk());
    }
    @Test
    @WithMockUser(roles = "STUDENT")
    void testOhneCsrf() throws Exception {

        mockMvc.perform(post("/notizen/speichern")
                        .param("titel", "MergeSort"))
                .andExpect(status().isForbidden());
    }
    @Test
    @WithMockUser(roles = "STUDENT")
    void testNotizSpeichern() throws Exception {

        mockMvc.perform(post("/notizen/speichern")
                        .with(csrf())
                        .param("titel", "MergeSort")
                        .param("inhalt", "Sortieralgorithmus"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/start"));
    }
    @Test
    void testLoginErfolgreich() throws Exception {

        mockMvc.perform(formLogin()
                        .user("younes")
                        .password("lernen123"))
                .andExpect(authenticated());
    }
    @Test
    void testLoginFehlgeschlagen() throws Exception {

        mockMvc.perform(formLogin()
                        .user("younes")
                        .password("falsch"))
                .andExpect(unauthenticated());
    }


}