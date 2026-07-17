package com.deveshsharma.Advanced.Authentication.Backend.dto.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class LoginRequest(
    @field:Email("Invalid email address")
    val email: String,
    @field:NotBlank("Password can't be blank")
    val password: String)

data class SignUpRequest(
    @field:NotBlank(message = "Username cannot be blank")
    val username: String,
    @field:Email("Invalid email address.")
    val email: String,
    @field:NotBlank(message = "Password cannot be blank")
    @Pattern(
        regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,20}$",
        message = "Password must be 8-20 characters long, include at least one uppercase letter, one lowercase letter, one number, one special character, and no spaces."
    )
    val password: String)

data class OtpRequest(
    @field:NotBlank(message = "Username cannot be blank")
    val username: String,
    @field:NotBlank(message = "Otp cannot be blank")
    @field:Size(min = 6, max = 6, message = "Otp must be 6 characters long")
    val otp: String
)
