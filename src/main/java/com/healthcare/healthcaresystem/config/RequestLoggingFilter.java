package com.healthcare.healthcaresystem.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final long SLOW_REQUEST_THRESHOLD = 500; // ms

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        filterChain.doFilter(request, response);

        long duration = System.currentTimeMillis() - start;

        String path = request.getRequestURI();

        System.out.println("📊 API: " + path + " | Time: " + duration + "ms");

        // 🔥 Detect slow APIs
        if (duration > SLOW_REQUEST_THRESHOLD) {
            System.out.println("⚠️ SLOW API DETECTED: " + path);
        }
    }
}