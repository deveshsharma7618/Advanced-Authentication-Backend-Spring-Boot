package com.deveshsharma.Advanced.Authentication.Backend.filter

import com.deveshsharma.Advanced.Authentication.Backend.service.RateLimiterService
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter


@Component
class RateLimitFilter(
    private val limiter: RateLimiterService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        val ip = request.remoteAddr

        if(request.pathInfo != null && ip != null) {
            println(request.pathInfo)
        }


        if (!limiter.allowRequest(ip)) {
            response.status = 429
            response.writer.write("Too many requests")
            return
        }

        filterChain.doFilter(request, response)
    }
}