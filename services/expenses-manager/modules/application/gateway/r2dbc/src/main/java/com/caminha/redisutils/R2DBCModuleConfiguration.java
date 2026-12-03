package com.caminha.expensesmanager.domain;

import com.caminha.postgresutils.utils.config.R2DBCConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Import(R2DBCConfiguration.class)
@ComponentScan
@Configuration
public class R2DBCModuleConfiguration {
}
