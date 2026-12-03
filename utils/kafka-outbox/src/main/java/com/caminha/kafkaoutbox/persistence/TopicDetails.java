package com.caminha.kafkaoutbox.persistence;

import java.util.List;

public record TopicDetails(
        String name,
        List<String> supportedTypes
) {
}
