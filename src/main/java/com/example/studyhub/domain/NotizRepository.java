package com.example.studyhub.domain;
import com.example.studyhub.application.NotizService;
import java.util.List;

public interface NotizRepository  {

    void speichern(Lernnotiz notiz);

    List<Lernnotiz> alleNotizen();

    void alleLoeschen();
}