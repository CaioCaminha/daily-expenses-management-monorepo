package com.caminha.expensesmanager.domain.repositories;

import com.caminha.expensesmanager.domain.entities.TransactionDetailsEntity;
import com.caminha.expensesmanager.domain.entities.projections.TransactionDetailsUserProjection;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.util.UUID;

@Repository
public interface TransactionDetailsRepository extends ReactiveCrudRepository<TransactionDetailsEntity, String> {

    Flux<TransactionDetailsEntity> findByUserId(UUID userId);

    Flux<TransactionDetailsUserProjection> findByUserId(String userId);

}
