package com.inframind.ratelimit;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimitService rateLimitService;

    public RateLimitFilter(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String key;
        int maxRequests;

        if (auth != null && auth.isAuthenticated()) {

            String username = auth.getName();
            key = "USER_" + username;

            if (auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                maxRequests = 50;
            } else {
                maxRequests = 20;
            }

        } else {
            key = "IP_" + request.getRemoteAddr();
            maxRequests = 10;
        }

        if (!rateLimitService.isAllowed(key, maxRequests)) {

            response.setStatus(429);
            response.setContentType("application/json");
            response.getWriter().write("""
                {
                  "status": 429,
                  "error": "Too Many Requests",
                  "message": "Rate limit exceeded"
                }
            """);
            return;
        }

        filterChain.doFilter(request, response);
    }
}