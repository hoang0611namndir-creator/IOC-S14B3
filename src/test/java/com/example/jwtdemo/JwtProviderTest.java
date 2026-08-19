package com.example.jwtdemo;

import com.example.jwtdemo.jwt.JwtProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JwtProviderTest {

    @Autowired
    private JwtProvider jwtProvider;

    @Test
    void testGenerateAndValidateToken() {
        String username = "admin";
        String role = "ROLE_ADMIN";

        String token = jwtProvider.generateTokenFromUsernameAndRole(username, role);

        assertNotNull(token);
        String[] parts = token.split("\\.");
        assertEquals(3, parts.length, "JWT token must consist of 3 parts (Header, Payload, Signature)");

        // Decode Payload part
        String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]));
        System.out.println("=== GENERATED JWT TOKEN ===");
        System.out.println(token);
        System.out.println("=== DECODED PAYLOAD ===");
        System.out.println(payloadJson);
        System.out.println("==========================");

        assertTrue(jwtProvider.validateToken(token));
        assertEquals(username, jwtProvider.getUsernameFromJwt(token));
        assertTrue(payloadJson.contains("\"sub\":\"admin\""));
        assertTrue(payloadJson.contains("\"role\":\"ROLE_ADMIN\""));
        assertTrue(payloadJson.contains("\"iat\":"));
        assertTrue(payloadJson.contains("\"exp\":"));
    }
}
