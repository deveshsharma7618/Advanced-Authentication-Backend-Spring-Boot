package com.deveshsharma.Advanced.Authentication.Backend.model

import com.fasterxml.jackson.annotation.JsonFormat
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import java.time.Instant

@Entity
class RefreshToken(
    @Id
    @GeneratedValue
    val id: Long = 0,
    @ManyToOne
    val user: User,
    val tokenHash: String,
    val expiry: String,
    var revoked: Boolean = false
)