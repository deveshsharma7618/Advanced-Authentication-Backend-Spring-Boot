package com.deveshsharma.Advanced.Authentication.Backend.service

import com.deveshsharma.Advanced.Authentication.Backend.dto.request.LoginRequest
import com.deveshsharma.Advanced.Authentication.Backend.dto.request.SignUpRequest
import com.deveshsharma.Advanced.Authentication.Backend.dto.response.ApiResponse
import com.deveshsharma.Advanced.Authentication.Backend.dto.response.Tokens
import com.deveshsharma.Advanced.Authentication.Backend.model.User
import com.deveshsharma.Advanced.Authentication.Backend.repository.UserRepository
import com.deveshsharma.Advanced.Authentication.Backend.utils.Encoder
import org.springframework.data.repository.findByIdOrNull
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: BCryptPasswordEncoder,
    private val redisService: RedisService,
    private val emailService: EmailService,
    private val jwtService: JwtService,
) {

    fun login(loginRequest: LoginRequest) : ApiResponse {
        val user =
            userRepository.findByEmail(loginRequest.email) ?:   throw IllegalArgumentException("Invalid credentials")

        val password = user.hashedPassword

        if(passwordEncoder.matches(loginRequest.password, password)) {
            return ApiResponse(
                status = 200,
                message = "Login successful",
                data = user.toSafeUser()
            )
        }
        throw IllegalArgumentException("Invalid credentials")
    }

    fun signup(signUpRequest: SignUpRequest) : ApiResponse {
        val user = userRepository.findByEmail(signUpRequest.email) ?: userRepository.findByUsername(signUpRequest.username)
        println(user?.toSafeUser())

        if(user != null) {
            println("User already exists")
            return ApiResponse(
                status = 200,
                message = "User already exists",
                data = user.toSafeUser()
            )
        }

        val hashedPassword =  passwordEncoder.encode(signUpRequest.password)
        val otp = emailService.sendOtpEmail()
        println(otp)

        val newUser = User(
            email = signUpRequest.email,
            username = signUpRequest.username,
            hashedPassword = hashedPassword,
        )

        redisService.save(newUser.username + otp, newUser)

        println("New user created : ${newUser.toString()}")

        return ApiResponse(
            status = 201,
            message = "User created successfully",
            data = newUser.toSafeUser()
        )
    }

    fun getAllUsers(): List<SafeUser> {
        return userRepository.findAll().map { user -> user.toSafeUser() }
    }

    fun verifyOtp(username: String, otp: String): ApiResponse {
        val savedUser = redisService.get(username + otp) as? User
        if(savedUser != null) {

            userRepository.save(savedUser)

            val accessToken = jwtService.generateAccessToken(savedUser.username, savedUser.email, "ROLE_USER")
            val refreshToken = jwtService.generateRefreshToken(savedUser.username, savedUser.email,)
            return ApiResponse(
                status = 201,
                message = "Otp verification successful.",
                data = Tokens(
                    accessToken,
                    refreshToken
                )
            )
        }

        return ApiResponse(
            status = 400,
            message = "Invalid otp",
            data = null
        )
    }
}

data class SafeUser(val username: String, val email: String)

fun User.toSafeUser() : SafeUser{
    return SafeUser(this.username,this.email)
}


