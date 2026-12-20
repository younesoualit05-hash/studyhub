package com.example.studyhub.notizen.application.events;

import java.util.UUID;

public record NotizErstellt(
        UUID notizId,
        String titel) {

}