package com.caminha.expensesmanager.application.gateway.r2dbc;

import com.caminha.jsonutils.JsonUtilsConfiguration;
import com.caminha.kafkaoutbox.consumer.OutboxEvent;
import com.caminha.kafkaoutbox.persistence.OrderingKeyExtractor;
import com.caminha.kafkaoutbox.persistence.OutboxBaseClass;
import com.caminha.kafkaoutbox.persistence.OutboxPersistenceProvider;
import com.caminha.postgresutils.config.R2DBCProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.r2dbc.pool.ConnectionPool;
import io.r2dbc.pool.ConnectionPoolConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionFactory;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.*;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.postgresql.PostgreSQLContainer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Configuration
@Import(JsonUtilsConfiguration.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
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
        ConnectionFactory connectionFactory =  new PostgresqlConnectionFactory(
                PostgresqlConnectionConfiguration
                        .builder()
                        .username(properties.getUser())
                        .password(properties.getPassword())
                        .database(properties.getName())
                        .host(properties.getServer().getHost())
                        .port(properties.getServer().getPort())
                        //adding AlertType to EnumMap
                        //driver also registers an array variant of the codec alert_type[]
//                        .codecRegistrar(
//                                EnumCodec.builder()
//                                        .withEnum("alert_type", AlertType.class)
//                                        .build()
//                        )
                        .build()
        );
        return connectionFactory;
    }

}
