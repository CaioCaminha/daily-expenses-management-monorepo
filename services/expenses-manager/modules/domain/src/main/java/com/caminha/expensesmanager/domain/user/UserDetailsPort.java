package com.caminha.expensesmanager.domain.user;

import reactor.core.publisher.Mono;

public interface UserDetailsPort {

    Mono<UserDetails> upsertUser(UserDetailsRequest user);

    Mono<UserDetails> getByEmail(String email);

}
