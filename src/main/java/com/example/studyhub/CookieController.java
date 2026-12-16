package com.example.studyhub;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class CookieController {
    @GetMapping("/cookie/setzen")
    public String cookieSetzen(HttpServletResponse response) {
        Cookie cookie = new Cookie("fach","informatik");
        cookie.setMaxAge(60 * 60 * 7);
        response.addCookie(cookie);
        return "Cookie wurde gesetzt";
    }
    @GetMapping("/cookie/lesen")
    public String cookieLesen(@CookieValue(value="fach", defaultValue = "Kein Fach ausgewählt") String fach) {
        return "Dein gespeichertes Fach: " + fach;
    }
    @GetMapping("/cookie/loeschen")
    public String cookieLoeschen(HttpServletResponse response) {
        Cookie cookie = new Cookie("fach","");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
        return "Cookie wurde gelöscht";
    }
}

