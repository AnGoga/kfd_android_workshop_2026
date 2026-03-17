package com.kfd.backend.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.util.Date
import javax.crypto.SecretKey

@Component
class JwtUtil {
    @Value("\${jwt.secret}")
    private lateinit var secret: String

    @Value("\${jwt.expiration}")
    private var expiration: Long = 0

    private fun getKey(): SecretKey = Keys.hmacShaKeyFor(secret.toByteArray())

    fun generateToken(email: String): String = Jwts.builder()
        .subject(email)
        .issuedAt(Date())
        .expiration(Date(System.currentTimeMillis() + expiration))
        .signWith(getKey())
        .compact()

    fun extractEmail(token: String): String = Jwts.parser()
        .verifyWith(getKey())
        .build()
        .parseSignedClaims(token)
        .payload
        .subject

    fun isValid(token: String): Boolean = try {
        Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token)
        true
    } catch (e: Exception) {
        false
    }
}
