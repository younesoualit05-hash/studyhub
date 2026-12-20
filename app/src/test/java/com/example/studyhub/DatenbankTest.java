package com.example.studyhub;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@JdbcTest
@Import(TestcontainerKonfiguration.class)
class DatenbankTest {

    @Autowired
    JdbcTemplate db;

    @Test
    void testDatenbankVerbindung() {

        Integer ergebnis = db.queryForObject(
                "SELECT 5 + 3",
                Integer.class
        );

        assertEquals(8, ergebnis);
    }
}