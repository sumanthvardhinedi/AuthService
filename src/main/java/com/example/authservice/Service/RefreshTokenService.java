package com.example.authservice.Service;

import com.example.authservice.Entites.RefreshToken;
import com.example.authservice.Entites.UserInfo;
import com.example.authservice.Repositry.RefreshTokenRepo;
import com.example.authservice.Repositry.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepo refreshTokenRepository;
    private final UserRepo userRepository;

    // Create a new refresh token for a user
    public RefreshToken createRefreshToken(String username) {
        UserInfo userInfo = Optional.ofNullable(UserRepo.findByUsername(username))
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        RefreshToken refreshToken = RefreshToken.builder()
                .userInfo(userInfo)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(600_000))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    // Find refresh token by token string
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    // Verify token expiration
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token expired. Please login again.");
        }
        return token;
    }
}
