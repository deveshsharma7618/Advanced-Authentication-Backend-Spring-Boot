package com.deveshsharma.Advanced.Authentication.Backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cache.annotation.EnableCaching
import java.util.TimeZone

@SpringBootApplication
@EnableCaching
class AdvancedAuthenticationBackendApplication

fun main(args: Array<String>) {
	TimeZone.setDefault(TimeZone.getTimeZone("UTC"))
	runApplication<AdvancedAuthenticationBackendApplication>(*args)
}
