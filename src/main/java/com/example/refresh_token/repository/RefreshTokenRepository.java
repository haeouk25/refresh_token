package com.example.refresh_token.repository;

import com.example.refresh_token.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenAndUsedFalse(String token);
    void deleteByUserId(Long userId);
    void deleteByToken(String token);
}