package com.deveshsharma.Advanced.Authentication.Backend.model

import com.fasterxml.jackson.annotation.JsonFormat
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "users")
class User(
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    var id: String? = null,
    @Column(unique = true)
    var username: String,
    @Column(unique = true)
    var email : String,
    var hashedPassword: String,
    var createdAt: String = Instant.now().toString(),
    @Enumerated(EnumType.STRING)
    var role: Role = Role.ROLE_USER,

)
enum class Role {
    ROLE_USER,
    ROLE_ADMIN
}
