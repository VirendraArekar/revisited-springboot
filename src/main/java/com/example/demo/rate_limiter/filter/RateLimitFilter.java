package com.example.demo.rate_limiter.filter;

import java.io.IOException;

import com.example.demo.rate_limiter.config.RateLimitConfig;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.github.benmanes.caffeine.cache.Cache;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.ConsumptionProbe;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final Cache<String, Bucket> cache;

    private final RateLimitConfig rateLimitConfig;

    public RateLimitFilter(
        Cache<String, Bucket> cache,
        RateLimitConfig rateLimitConfig) {

        this.cache = cache;
        this.rateLimitConfig = rateLimitConfig;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI()
            .substring(request.getContextPath().length());
        return !path
            .startsWith("/api/rate-limiter/");
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
        throws ServletException, IOException {

        String clientIp = getClientIp(request);

        Bucket bucket = cache.get(
            clientIp,
            key -> rateLimitConfig.createBucket()
        );

        ConsumptionProbe probe =
            bucket.tryConsumeAndReturnRemaining(1);

        if (probe.isConsumed()) {

            response.setHeader(
                "X-Rate-Limit-Remaining",
                String.valueOf(probe.getRemainingTokens())
            );

            filterChain.doFilter(request, response);

        } else {

            long waitTime = probe.getNanosToWaitForRefill();

            long retryAfterSeconds =
                (waitTime + 999_999_999L) / 1_000_000_000L;

            response.setStatus(
                HttpStatus.TOO_MANY_REQUESTS.value()
            );

            response.setHeader(
                "Retry-After",
                String.valueOf(retryAfterSeconds)
            );

            response.setContentType("application/json");

            response.getWriter().write(
                """
                {
                  "status": 429,
                  "error": "Too Many Requests",
                  "message": "API rate limit exceeded. Please try again later."
                }
                """
            );
        }
    }

    private String getClientIp(HttpServletRequest request) {

        return request.getRemoteAddr();
    }
}
