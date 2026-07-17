package com.deveshsharma.Advanced.Authentication.Backend.service

import org.springframework.stereotype.Service

@Service
class EmailService {

    fun generateOtp(): String {
        val otp = (10000000..99999999).random()
        return otp.toString()
    }

    fun sendOtpEmail() : String {
        val otp = generateOtp()
        return otp
    }

}