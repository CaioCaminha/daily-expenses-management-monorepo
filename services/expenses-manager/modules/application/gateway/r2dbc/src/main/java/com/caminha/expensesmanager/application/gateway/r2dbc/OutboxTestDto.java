package com.caminha.expensesmanager.application.gateway.r2dbc;


import com.caminha.kafkaoutbox.persistence.OutboxBaseClass;

public record OutboxTestDto(
        @Override String type,
        String data
) implements OutboxBaseClass {
}
