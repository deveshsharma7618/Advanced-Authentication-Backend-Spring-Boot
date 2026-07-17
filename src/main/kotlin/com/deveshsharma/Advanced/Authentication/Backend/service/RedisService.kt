package com.deveshsharma.Advanced.Authentication.Backend.service

import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class RedisService(
    private val redisTemplate: RedisTemplate<String, Any>
) {

    fun save(key: String, value: Any) {
        redisTemplate.opsForValue().set(key, value)
    }

    fun get(key: String): Any? {
        return redisTemplate.opsForValue().get(key)
    }

    fun delete(key: String) {
        redisTemplate.delete(key)
    }

    fun saveWithExpiry(
        key: String,
        value: Any,
        seconds: Long
    ) {
        redisTemplate
            .opsForValue()
            .set(key, value, Duration.ofSeconds(seconds))
    }

}