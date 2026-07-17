package com.deveshsharma.Advanced.Authentication.Backend.repository

import com.deveshsharma.Advanced.Authentication.Backend.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, String> {
    fun findByEmail(email: String): User?
    fun findByUsername(username: String): User?
}