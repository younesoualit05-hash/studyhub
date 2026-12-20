package com.example.studyhub.notizen.domain;

public record NotizTitel(String wert) {

    public NotizTitel {

        if (wert == null || wert.isBlank()) {
            throw new IllegalArgumentException(
                    "Titel darf nicht leer sein"
            );
        }

        if (wert.length() > 50) {
            throw new IllegalArgumentException(
                    "Titel ist zu lang"
            );
        }
    }
}