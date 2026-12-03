package com.caminha.redisutils;

public record  SimpleRedisKey<K>(
        String cacheName,
        K key
) {
}
