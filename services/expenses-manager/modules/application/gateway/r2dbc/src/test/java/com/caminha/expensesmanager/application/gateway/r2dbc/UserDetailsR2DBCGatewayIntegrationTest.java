package com.caminha.expensesmanager.application.gateway.r2dbc;

import com.caminha.expensesmanager.application.gateway.r2dbc.entities.UserDetailsEntity;
import com.caminha.expensesmanager.application.gateway.r2dbc.repositories.UserDetailsRepository;
import io.r2dbc.spi.ConnectionFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.Arrays;
import java.util.UUID;


// Inherits context configuration from TestConfiguration class
//@SpringJUnitConfig

@ActiveProfiles("test")
@SpringBootTest(
        classes = {BaseR2DBCTest.class}
)
@ContextConfiguration(
        initializers = {R2DBCApplicationContextInitializer.class}
)
public class UserDetailsR2DBCGatewayIntegrationTest {

    @Autowired
    UserDetailsR2DBCGateway classUnderTest;

    @Autowired
    UserDetailsRepository repository;

    @Autowired
    ConfigurableApplicationContext context;

    //todo - find a way of populating properties expected by R2DBCConfiguration when starting the container

    @Test
    public void test() {
        context.getBeanFactory();

        repository.save(UserDetailsEntity.of(
                UUID.randomUUID(),
                "name",
                "name",
                "name",
                "email"
        )).block();

        Assertions.assertNotNull(repository.findByEmail("email"));
    }
}
