package com.deveshsharma.Advanced.Authentication.Backend.dto.response

data class ApiResponse(
    val status: Int,
    val message: String,
    val data: Any? = null
)

