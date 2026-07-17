package com.deveshsharma.Advanced.Authentication.Backend.service

import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class RateLimiterService(
    private val redisTemplate: RedisTemplate<String, Any>
) {

    fun allowRequest(ip: String): Boolean {

        val key = "rate:$ip"
        val count = redisTemplate.opsForValue().increment(key)
        println("Allowing request: $ip and count is $count")

        if (count == 1L) {
            redisTemplate.expire(
                key,
                Duration.ofMinutes(1)
            )
        }
        return count!! <= 100
    }
}