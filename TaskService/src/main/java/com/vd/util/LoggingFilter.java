package com.vd.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoggingFilter extends OncePerRequestFilter {

//    private static final Logger LOGGER =
//            LoggerFactory.getLogger(LoggingFilter.class);
	
    //all request/response logs into a separate log file using Logback configuration.
    private static final Logger LOGGER = LoggerFactory.getLogger("REQUEST_RESPONSE_LOGGER");


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        // Generate Trace ID
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        // Add Trace ID in response header
        response.setHeader("X-Trace-Id", traceId);

        // Wrap request & response
        ContentCachingRequestWrapper requestWrapper =
                new ContentCachingRequestWrapper(request);

        ContentCachingResponseWrapper responseWrapper =
                new ContentCachingResponseWrapper(response);

        try {

            filterChain.doFilter(requestWrapper, responseWrapper);

        } finally {

            logRequest(requestWrapper);

            logResponse(responseWrapper, startTime);

            // Copy response body back to actual response
            responseWrapper.copyBodyToResponse();

            MDC.clear();
        }
    }

    /**
     * Log Incoming Request
     */
    private void logRequest(ContentCachingRequestWrapper request) {

        String requestBody = new String(
                request.getContentAsByteArray(),
                StandardCharsets.UTF_8);

        LOGGER.info("""
                
                ===== Incoming Request =====
                Method       : {}
                URI          : {}
                Query Params : {}
                Request Body : {}
                ============================
                """,
                request.getMethod(),
                request.getRequestURI(),
                request.getQueryString(),
                requestBody);
    }

    /**
     * Log Outgoing Response
     */
    private void logResponse(ContentCachingResponseWrapper response,
                             long startTime) {

        String responseBody = new String(
                response.getContentAsByteArray(),
                StandardCharsets.UTF_8);

        long timeTaken = System.currentTimeMillis() - startTime;

        LOGGER.info("""
                
                ===== Outgoing Response =====
                Status Code  : {}
                Response Body: {}
                Time Taken   : {} ms
                =============================
                """,
                response.getStatus(),
                responseBody,
                timeTaken);
    }
}
