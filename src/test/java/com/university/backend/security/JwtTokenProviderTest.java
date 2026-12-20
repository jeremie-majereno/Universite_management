package com.university.backend.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class JwtTokenProviderTest {

    private JwtTokenProvider jwtProvider;
    private static final String SECRET = "TestSecretKeyForJWTSigningMustBeLongEnough1234567890";
    private static final long EXPIRATION_MS = 900_000L;

    @BeforeEach
    void setUp() {
        jwtProvider = new JwtTokenProvider();
        ReflectionTestUtils.setField(jwtProvider, "jwtSecret", SECRET);
        ReflectionTestUtils.setField(jwtProvider, "jwtExpirationMs", EXPIRATION_MS);
    }

    @Test
    void generateTokenFromEmail_shouldReturnValidToken() {
        String token = jwtProvider.generateTokenFromEmail("test@uni.com", UUID.randomUUID().toString());
        assertThat(token).isNotBlank();
    }

    @Test
    void validateToken_withValidToken_shouldReturnTrue() {
        String token = jwtProvider.generateTokenFromEmail("test@uni.com", UUID.randomUUID().toString());
        assertThat(jwtProvider.validateToken(token)).isTrue();
    }

    @Test
    void validateToken_withInvalidToken_shouldReturnFalse() {
        assertThat(jwtProvider.validateToken("not.a.valid.token")).isFalse();
    }

    @Test
    void validateToken_withExpiredToken_shouldReturnFalse() {
        JwtTokenProvider shortLivedProvider = new JwtTokenProvider();
        ReflectionTestUtils.setField(shortLivedProvider, "jwtSecret", SECRET);
        ReflectionTestUtils.setField(shortLivedProvider, "jwtExpirationMs", -1L);

        String token = shortLivedProvider.generateTokenFromEmail("test@uni.com", UUID.randomUUID().toString());
        assertThat(shortLivedProvider.validateToken(token)).isFalse();
    }

    @Test
    void getEmailFromToken_shouldReturnCorrectEmail() {
        String email = "student@uni.com";
        String token = jwtProvider.generateTokenFromEmail(email, UUID.randomUUID().toString());
        assertThat(jwtProvider.getEmailFromToken(token)).isEqualTo(email);
    }

    @Test
    void generateToken_fromAuthentication_shouldWork() {
        var userDetails = new UserDetailsImpl(mockUser());
        Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, List.of());
        String token = jwtProvider.generateToken(auth);
        assertThat(token).isNotBlank();
        assertThat(jwtProvider.validateToken(token)).isTrue();
    }

    @Test
    void getExpirationSeconds_shouldMatchConfiguration() {
        assertThat(jwtProvider.getExpirationSeconds()).isEqualTo((int) (EXPIRATION_MS / 1000));
    }

    private com.university.backend.entity.User mockUser() {
        com.university.backend.entity.Student student = new com.university.backend.entity.Student();
        ReflectionTestUtils.setField(student, "id", UUID.randomUUID());
        student.setEmail("test@uni.com");
        student.setPassword("encoded");
        student.setName("Test User");
        return student;
    }
}
