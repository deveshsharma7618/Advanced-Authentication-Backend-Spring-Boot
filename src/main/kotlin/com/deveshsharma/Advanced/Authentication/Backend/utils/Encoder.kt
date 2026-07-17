package com.deveshsharma.Advanced.Authentication.Backend.utils

import org.springframework.context.annotation.Bean
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

@Component
class Encoder {
    @Bean
    fun passwordEncoder() = BCryptPasswordEncoder()
}