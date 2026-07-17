package com.deveshsharma.Advanced.Authentication.Backend.service

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.*
import javax.crypto.SecretKey

@Service
class JwtService(

    @Value("\${jwt.access.secret}")
    private val accessSecret: String,

    @Value("\${jwt.refresh.secret}")
    private val refreshSecret: String,

    @Value("\${jwt.access.expiration}")
    private val accessExpiration: Long,

    @Value("\${jwt.refresh.expiration}")
    private val refreshExpiration: Long
) {

    private fun accessKey(): SecretKey =
        Keys.hmacShaKeyFor(accessSecret.toByteArray())

    private fun refreshKey(): SecretKey =
        Keys.hmacShaKeyFor(refreshSecret.toByteArray())

    fun generateAccessToken(
        username: String,
        email: String,
        role: String
    ): String {

        val now = Date()

        val expiry = Date(now.time + accessExpiration)

        return Jwts.builder()
            .subject(email)
            .claim("username", username)
            .claim("role", role)
            .issuedAt(now)
            .expiration(expiry)
            .signWith(accessKey())
            .compact()
    }

    fun generateRefreshToken(
        username: String,
        email: String
    ): String {

        val now = Date()

        val expiry = Date(now.time + refreshExpiration)

        return Jwts.builder()
            .subject(email)
            .claim("username", username)
            .id(UUID.randomUUID().toString())
            .issuedAt(now)
            .expiration(expiry)
            .signWith(refreshKey())
            .compact()
    }

    fun extractEmail(token: String): String =
        extractAccessClaim(token) { it.subject }

    fun extractUserNameFromAccess(token: String): String =
        extractAccessClaim(token) {
            it["username"] as String
        }

    fun extractUserNameFromRefresh(token: String): String =
        extractRefreshClaim(token) {
            it["userId"] as String
        }

    fun extractJti(token: String): String =
        extractRefreshClaim(token) { it.id }

    fun isAccessTokenValid(
        token: String,
        email: String
    ): Boolean {
        val prevEmail = extractEmail(token)
        return prevEmail == email && !isAccessExpired(token)
    }

    fun isRefreshTokenValid(
        token: String,
        email: String
    ): Boolean {
        val prevEmail = extractRefreshClaim(token) { it.subject }

        return prevEmail == email && !isRefreshExpired(token)
    }

    private fun isAccessExpired(token: String): Boolean =
        extractAccessClaim(token) { it.expiration }
            .before(Date())

    private fun isRefreshExpired(token: String): Boolean =
        extractRefreshClaim(token) { it.expiration }
            .before(Date())

    fun <T> extractAccessClaim(
        token: String,
        resolver: (Claims) -> T
    ): T {

        val claims = Jwts.parser()
            .verifyWith(accessKey())
            .build()
            .parseSignedClaims(token)
            .payload

        return resolver(claims)
    }

    fun <T> extractRefreshClaim(
        token: String,
        resolver: (Claims) -> T
    ): T {

        val claims = Jwts.parser()
            .verifyWith(refreshKey())
            .build()
            .parseSignedClaims(token)
            .payload

        return resolver(claims)
    }
}