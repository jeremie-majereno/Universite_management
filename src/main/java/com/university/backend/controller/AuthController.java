package com.university.backend.controller;

import com.university.backend.dto.auth.*;
import com.university.backend.entity.RefreshToken;
import com.university.backend.entity.User;
import com.university.backend.repository.UserRepository;
import com.university.backend.security.JwtTokenProvider;
import com.university.backend.security.UserDetailsImpl;
import com.university.backend.service.AuthService;
import com.university.backend.service.RateLimitingService;
import com.university.backend.service.RefreshTokenService;
import com.university.backend.exception.BadRequestException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider jwtProvider;
    private final RefreshTokenService refreshTokenService;
    private final UserRepository userRepository;
    private final RateLimitingService rateLimitingService;

    @Value("${app.cookie.secure:false}")
    private boolean cookieSecure;

    // ─── Login ────────────────────────────────────────────────

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest servletRequest,
            HttpServletResponse response) {
        String clientIp = getClientIp(servletRequest);
        if (!rateLimitingService.tryConsume(clientIp) || !rateLimitingService.tryConsume(request.getEmail())) {
            throw new BadRequestException("Too many login attempts. Please try again in 15 minutes.");
        }
        UserResponse user = authService.login(request);
        issueTokenCookies(user.getId().toString(), user.getEmail(), response);
        return ResponseEntity.ok(user);
    }

    private String getClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        return (forwarded != null) ? forwarded.split(",")[0].trim() : request.getRemoteAddr();
    }

    // ─── Register ─────────────────────────────────────────────

    @PostMapping("/register/student")
    public ResponseEntity<UserResponse> registerStudent(
            @Valid @RequestBody RegisterStudentRequest request,
            HttpServletResponse response) {
        UserResponse user = authService.registerStudent(request);
        issueTokenCookies(user.getId().toString(), user.getEmail(), response);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/register/professor")
    public ResponseEntity<UserResponse> registerProfessor(
            @Valid @RequestBody RegisterProfessorRequest request,
            HttpServletResponse response) {
        UserResponse user = authService.registerProfessor(request);
        issueTokenCookies(user.getId().toString(), user.getEmail(), response);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/register/admin")
    public ResponseEntity<UserResponse> registerAdmin(
            @Valid @RequestBody RegisterAdminRequest request,
            HttpServletResponse response) {
        UserResponse user = authService.registerAdmin(request);
        issueTokenCookies(user.getId().toString(), user.getEmail(), response);
        return ResponseEntity.ok(user);
    }

    // ─── Refresh ──────────────────────────────────────────────

    @PostMapping("/refresh")
    public ResponseEntity<Void> refresh(HttpServletRequest request, HttpServletResponse response) {
        String refreshToken = extractCookie(request, "refresh_token");
        if (refreshToken == null) {
            return ResponseEntity.status(401).build();
        }
        try {
            RefreshToken rt = refreshTokenService.validate(refreshToken);
            User user = rt.getUser();
            // Rotate: revoke old, issue new
            refreshTokenService.revokeByUserId(user.getId());
            issueTokenCookies(user.getId().toString(), user.getEmail(), response);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            clearCookies(response);
            return ResponseEntity.status(401).build();
        }
    }

    // ─── Logout ───────────────────────────────────────────────

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            HttpServletResponse response) {
        if (userDetails != null) {
            refreshTokenService.revokeByUserId(userDetails.getId());
        }
        clearCookies(response);
        return ResponseEntity.ok().build();
    }

    // ─── Me ───────────────────────────────────────────────────

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userRepository.findByEmail(userDetails.getEmail()).orElseThrow();
        return ResponseEntity.ok(new UserResponse(
                user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getAvatar()
        ));
    }

    // ─── Helpers ──────────────────────────────────────────────

    private void issueTokenCookies(String userId, String email, HttpServletResponse response) {
        String accessToken = jwtProvider.generateTokenFromEmail(email, userId);
        RefreshToken rt = refreshTokenService.createRefreshToken(
                userRepository.findByEmail(email).orElseThrow().getId()
        );

        response.addCookie(buildCookie("access_token", accessToken,
                jwtProvider.getExpirationSeconds(), "/"));
        response.addCookie(buildCookie("refresh_token", rt.getToken(),
                7 * 24 * 3600, "/api/auth"));
    }

    private Cookie buildCookie(String name, String value, int maxAge, String path) {
        Cookie cookie = new Cookie(name, value);
        cookie.setHttpOnly(true);
        cookie.setSecure(cookieSecure);
        cookie.setMaxAge(maxAge);
        cookie.setPath(path);
        cookie.setAttribute("SameSite", "Lax");
        return cookie;
    }

    private void clearCookies(HttpServletResponse response) {
        Cookie access = new Cookie("access_token", "");
        access.setMaxAge(0);
        access.setPath("/");
        access.setHttpOnly(true);

        Cookie refresh = new Cookie("refresh_token", "");
        refresh.setMaxAge(0);
        refresh.setPath("/api/auth");
        refresh.setHttpOnly(true);

        response.addCookie(access);
        response.addCookie(refresh);
    }

    private String extractCookie(HttpServletRequest request, String name) {
        if (request.getCookies() == null) return null;
        return Arrays.stream(request.getCookies())
                .filter(c -> name.equals(c.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }
}
