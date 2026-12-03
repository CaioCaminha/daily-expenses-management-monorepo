package com.caiocaminha.javadailyexpenses;

import com.caiocaminha.expensesmanager.core.application.ExpensesManagerApplication;
import com.caminha.expensesmanager.domain.UserDetailsR2DBCGateway;
import com.caminha.expensesmanager.domain.entities.UserDetailsEntity;
import com.caminha.expensesmanager.domain.repositories.UserDetailsRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.UUID;


// Inherits context configuration from TestConfiguration class
@SpringJUnitConfig
@Testcontainers
@SpringBootTest(
        classes = {ExpensesManagerApplication.class},
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class UserDetailsR2DBCGatewayIntegrationTest extends TestConfiguration {

    @Autowired
    UserDetailsR2DBCGateway classUnderTest;

    @Autowired
    UserDetailsRepository repository;

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:9.6.12");



    @Test
    public void test() {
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
