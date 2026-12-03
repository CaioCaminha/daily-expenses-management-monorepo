package com.caminha.kafkaoutbox.persistence;

public interface OutboxBaseClass {
    String type = "";

    String type();
}
