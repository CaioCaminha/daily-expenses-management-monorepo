package com.caminha.kafkaoutbox.persistence;

@FunctionalInterface
public interface OrderingKeyExtractor<T> {
    String extract(T payload);
}
