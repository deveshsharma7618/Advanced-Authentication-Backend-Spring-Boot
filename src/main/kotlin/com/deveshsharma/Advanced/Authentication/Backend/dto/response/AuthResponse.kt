package com.deveshsharma.Advanced.Authentication.Backend.dto.response

data class User(val username: String, val email: String)

data class Tokens(val accessToken: String, val refreshToken: String)
