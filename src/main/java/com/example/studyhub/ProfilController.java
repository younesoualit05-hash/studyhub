package com.example.studyhub;

import java.security.Principal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
public class ProfilController {

    @GetMapping("/profil")
    public String profil(Principal principal) {
        return "Angemeldet als: " + principal.getName();
    }
    @GetMapping("/profil/details")
    public String details(Authentication authentication) {

        return "Benutzer: " + authentication.getName()
                + " Rollen: " + authentication.getAuthorities();
    }
    @GetMapping("/profil/rolle")
    public String getRolle(Authentication authentication) {
        return "Deine Berechtigungen: " + authentication.getAuthorities();
    }
}