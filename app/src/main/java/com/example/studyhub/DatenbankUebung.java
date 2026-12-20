package com.example.studyhub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("jdbc-uebung")
public class DatenbankUebung implements CommandLineRunner {

    private final JdbcTemplate db;

    public DatenbankUebung(JdbcTemplate db) {
        this.db = db;
    }

    @Override
    public void run(String... args) {

        db.update(
                "INSERT INTO uebung_crud (titel, inhalt) VALUES (?, ?)",
                "HeapSort",
                "Sortieralgorithmus"
        );

        List<UebungNotiz> notizen = db.query(
                "SELECT * FROM uebung_crud WHERE titel = ?",
                new DataClassRowMapper<>(UebungNotiz.class),
                "HeapSort"
        );
            db.update(
                    "UPDATE "
            );
        System.out.println(notizen);
    }
}