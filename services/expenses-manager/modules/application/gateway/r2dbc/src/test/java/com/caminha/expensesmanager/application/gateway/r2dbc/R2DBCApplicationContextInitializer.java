package com.caminha.expensesmanager.application.gateway.r2dbc;

import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.testcontainers.postgresql.PostgreSQLContainer;

public class R2DBCApplicationContextInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    private PostgreSQLContainer container = new PostgreSQLContainer("postgres:9.6.12");


    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        container.start();
        TestPropertyValues.of(
                "db.url=" + "r2dbc:postgresql://" + container.getHost() + ":" +
                        container.getMappedPort(5432) + "/" + container.getDatabaseName(),
                "db.server.port=" + container.getMappedPort(5432),
                "db.server.host=" + container.getHost(),
                "db.name=" + container.getDatabaseName(),
                "db.user=" + container.getUsername(),
                "db.password=" + container.getPassword(),
                "spring.datasource.url=" + container.getJdbcUrl(),
                "spring.datasource.username=" + container.getUsername(),
                "spring.datasource.password=" + container.getPassword()
        ).applyTo(applicationContext);
    }
}
