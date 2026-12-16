package com.example.studyhub;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.List;
import java.util.ArrayList;
@Service
@SessionScope
public class NotizService {
    private final List<NotizForm> notizen = new ArrayList<>();
    public void speichern(NotizForm form) {
        notizen.add(form);
    }
    public List<NotizForm> alleNotizen() {
        return notizen;
    }

}
