package com.example.studyhub.notizen.domain;
import java.util.List;

public interface NotizRepository  {

    void speichern(Lernnotiz notiz);

    List<Lernnotiz> alleNotizen();

    void alleLoeschen();
}