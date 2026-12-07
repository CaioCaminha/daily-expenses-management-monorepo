package com.caminha.expensesmanager.application.usecaseconfiguration;

import com.caminha.expensesmanager.domain.transactionDetails.TransactionDetailsPort;
import com.caminha.expensesmanager.usecase.CreateTransactionUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    public CreateTransactionUseCase createTransactionUseCase(
           TransactionDetailsPort transactionDetailsPort
    ) {
        return new CreateTransactionUseCase(
                transactionDetailsPort
        );
    }

}
