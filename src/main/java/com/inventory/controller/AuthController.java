package com.inventory.controller;
import com.inventory.entity.AppUser;
import com.inventory.repository.AppUserRepository;
import com.inventory.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory/auth")
public class AuthController {
    @Autowired private AuthService authService;
    @Autowired private AppUserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        return ResponseEntity.ok(authService.login(request.get("username"), request.get("password")));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser user = userRepository.findByUsername(username).orElseThrow();
        authService.revokeAllUserTokens(user);
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok("Đã đăng xuất và thu hồi Token.");
    }
}