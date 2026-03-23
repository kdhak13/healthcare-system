package com.healthcare.healthcaresystem.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.healthcare.healthcaresystem.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DbTimingInterceptor implements HandlerInterceptor {

    @Autowired
    private AuditService auditService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("startTime", System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

        long start = (long) request.getAttribute("startTime");
        long time = System.currentTimeMillis() - start;

        if (time > 200) {
            auditService.log("SLOW_DB", "Request took " + time + " ms");
        }
    }
}