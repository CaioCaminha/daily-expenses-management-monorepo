package com.caminha.expensesmanager.domain.transactionDetails;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface TransactionDetailsPort {
    Flux<TransactionDetails> findByUserId(UUID userId);

    Mono<TransactionDetails> upsert(TransactionDetails transactionDetails);
}
