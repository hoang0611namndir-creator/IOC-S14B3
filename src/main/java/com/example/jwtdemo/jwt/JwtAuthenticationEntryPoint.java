package com.example.jwtdemo.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {
        log.error("Unauthorized error: {}", authException.getMessage());

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        // Check if a specific JWT exception was attached by JwtAuthenticationFilter
        Exception jwtException = (Exception) request.getAttribute("exception");
        String message = "Unauthorized: Token không hợp lệ hoặc đã hết hạn";

        if (jwtException instanceof ExpiredJwtException) {
            message = "Unauthorized: Token đã hết hạn";
        } else if (jwtException instanceof SignatureException) {
            message = "Unauthorized: Chữ ký Token không hợp lệ";
        } else if (jwtException instanceof MalformedJwtException) {
            message = "Unauthorized: Cấu trúc Token không hợp lệ";
        } else if (jwtException instanceof UnsupportedJwtException) {
            message = "Unauthorized: Token không được hỗ trợ";
        } else if (jwtException instanceof IllegalArgumentException) {
            message = "Unauthorized: Chuỗi Token trống";
        }

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", new Date().toString());
        body.put("status", HttpServletResponse.SC_UNAUTHORIZED);
        body.put("error", "Unauthorized");
        body.put("message", message);
        body.put("path", request.getRequestURI());

        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
