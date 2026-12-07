package com.caminha.expensesmanager.application.gateway.r2dbc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(classes = {
        R2DBCModuleConfiguration.class,
        TestConfiguration.class
})
//@SpringBootTest(
//        classes = {R2DBCModuleConfiguration.class}
//)
@Import(TestConfiguration.class)
@ActiveProfiles("test")
public class BaseR2DBCTest {
}
