package com.caminha.expensesmanager.application.gateway.r2dbc;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

//@SpringJUnitConfig(classes = {
//        R2DBCModuleConfiguration.class,
//        TestConfiguration.class
//})
//@SpringBootTest(
//        classes = {R2DBCModuleConfiguration.class, TestConfiguration.class}
//)
@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan
@Import(
        value = {TestConfiguration.class, R2DBCModuleConfiguration.class}
)
@ActiveProfiles("test")
public class BaseR2DBCTest {
}
