package com.inframind.config;

import com.inframind.auth.JwtAuthenticationFilter;
import com.inframind.auth.JwtService;
import com.inframind.logging.CorrelationIdFilter;
import com.inframind.ratelimit.RateLimitFilter;
import com.inframind.ratelimit.RateLimitService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtService jwtService;
    private final RateLimitService rateLimitService;

    public SecurityConfig(JwtService jwtService,
                          RateLimitService rateLimitService) {
        this.jwtService = jwtService;
        this.rateLimitService = rateLimitService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CorrelationIdFilter correlationIdFilter() {
        return new CorrelationIdFilter();
    }

    @Bean
    public RateLimitFilter rateLimitFilter() {
        return new RateLimitFilter(rateLimitService);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        JwtAuthenticationFilter jwtFilter =
                new JwtAuthenticationFilter(jwtService);

        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**",
                                "/v3/api-docs",
                                "/actuator/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                // 1️⃣ Correlation ID first
                .addFilterBefore(correlationIdFilter(),
                        UsernamePasswordAuthenticationFilter.class)

                // 3️⃣ JWT authentication
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class)

                // 2️⃣ Rate limiting next
                .addFilterBefore(rateLimitFilter(),
                        UsernamePasswordAuthenticationFilter.class);



        return http.build();
    }
}