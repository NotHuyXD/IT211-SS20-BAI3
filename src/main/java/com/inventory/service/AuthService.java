package com.inventory.service;

import com.inventory.entity.AppUser;
import com.inventory.entity.UserToken;
import com.inventory.repository.AppUserRepository;
import com.inventory.repository.UserTokenRepository;
import com.inventory.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    @Autowired private AppUserRepository userRepository;
    @Autowired private UserTokenRepository userTokenRepository;
    @Autowired private JwtService jwtService;
    @Autowired private AuthenticationManager authenticationManager;

    @Transactional
    public Map<String, String> login(String username, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        AppUser user = userRepository.findByUsername(username).orElseThrow();

        String accessToken = jwtService.generateAccessToken(user.getUsername());
        String refreshToken = jwtService.generateRefreshToken(user.getUsername());

        revokeAllUserTokens(user);

        UserToken token = UserToken.builder()
                .user(user).accessToken(accessToken).refreshToken(refreshToken)
                .isExpired(false).isRevoked(false).build();
        userTokenRepository.save(token);

        return Map.of("accessToken", accessToken, "refreshToken", refreshToken);
    }

    @Transactional
    public void revokeAllUserTokens(AppUser user) {
        List<UserToken> validTokens = userTokenRepository.findAllActiveByUserId(user.getId());
        if (validTokens.isEmpty()) return;

        // Dùng Stream API để duyệt và cập nhật trạng thái
        validTokens.stream().forEach(token -> {
            token.setRevoked(true);
            token.setExpired(true);
        });
        userTokenRepository.saveAll(validTokens);
    }
}