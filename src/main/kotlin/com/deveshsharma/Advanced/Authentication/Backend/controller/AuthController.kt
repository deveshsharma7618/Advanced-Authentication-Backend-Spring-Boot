package com.deveshsharma.Advanced.Authentication.Backend.controller

import com.deveshsharma.Advanced.Authentication.Backend.dto.request.LoginRequest
import com.deveshsharma.Advanced.Authentication.Backend.dto.request.OtpRequest
import com.deveshsharma.Advanced.Authentication.Backend.dto.request.SignUpRequest
import com.deveshsharma.Advanced.Authentication.Backend.dto.response.ApiResponse
import com.deveshsharma.Advanced.Authentication.Backend.model.User
import com.deveshsharma.Advanced.Authentication.Backend.service.AuthService
import com.deveshsharma.Advanced.Authentication.Backend.service.SafeUser
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authService: AuthService,
) {

    @PostMapping("/signup")
    fun signup(@RequestBody request: SignUpRequest) : ResponseEntity<ApiResponse> {
        val response = authService.signup(request)
        return ResponseEntity.status(response.status).body(response)
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest) : ResponseEntity<ApiResponse> {
        val response = authService.login(request)
        return ResponseEntity.status(response.status).body(response)
    }

    @GetMapping
    fun test() : String {
        return "OK"
    }

    @GetMapping("/get-all-users")
    fun getAllUsers(): List<SafeUser> {
        return authService.getAllUsers()
    }

    @PostMapping("/verify-otp")
    fun verifyOtp(
        @RequestBody otpRequest: OtpRequest
    ) : ApiResponse{
        val response = authService.verifyOtp(otpRequest.username, otpRequest.otp)
        return response
    }

}