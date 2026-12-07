package com.caminha.expensesmanager.application.gateway.r2dbc;

import com.caminha.postgresutils.config.R2DBCConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Import(R2DBCConfiguration.class)
@ComponentScan
@Configuration
@EnableR2dbcRepositories
public class R2DBCModuleConfiguration {
}
