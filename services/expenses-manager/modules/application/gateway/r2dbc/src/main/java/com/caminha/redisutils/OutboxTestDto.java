package com.caminha.expensesmanager.domain;

import com.caminha.expensesmanager.domain.persistence.OutboxBaseClass;

public record OutboxTestDto(
        @Override String type,
        String data
) implements OutboxBaseClass {
}
