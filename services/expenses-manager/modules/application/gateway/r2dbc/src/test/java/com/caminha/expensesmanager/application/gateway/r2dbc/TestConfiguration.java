package com.caminha.expensesmanager.application.gateway.r2dbc;

import com.caminha.jsonutils.JsonUtilsConfiguration;
import com.caminha.kafkaoutbox.consumer.OutboxEvent;
import com.caminha.kafkaoutbox.persistence.OrderingKeyExtractor;
import com.caminha.kafkaoutbox.persistence.OutboxBaseClass;
import com.caminha.kafkaoutbox.persistence.OutboxPersistenceProvider;
import com.caminha.postgresutils.config.R2DBCProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Configuration
@Import(JsonUtilsConfiguration.class)
public class TestConfiguration {

    @Bean
    public OutboxPersistenceProvider outboxPersistenceProvider() {
        return new OutboxPersistenceProvider() {

            @Override
            public Flux<String> findOrderingKeysForUnpublishedMessages() {
                return Flux.empty();
            }

            @Override
            public Flux<OutboxEvent> findUnpublishedMessagesByOrderingKey(String orderingKey) {
                return Flux.empty();
            }

            @Override
            public Mono<Void> markAsSent(String id) {
                return Mono.empty();
            }

            @Override
            public <T extends OutboxBaseClass> Mono<OutboxEvent> save(T payload, OrderingKeyExtractor<T> orderingKeyExtractor) throws JsonProcessingException {
                return Mono.empty();
            }

        };
    }

    @Bean
    @Primary
    public ConnectionFactory connectionFactory(R2DBCProperties properties) {
        return ConnectionFactories.get(properties.getUrl());
    }

}
