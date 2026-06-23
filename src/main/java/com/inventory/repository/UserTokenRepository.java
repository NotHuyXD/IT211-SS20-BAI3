package com.inventory.repository;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import com.inventory.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    Optional<UserToken> findByAccessToken(String accessToken);
    Optional<UserToken> findByRefreshToken(String refreshToken);

    @Query("SELECT t FROM UserToken t WHERE t.user.id = :userId AND t.isRevoked = false AND t.isExpired = false")
    List<UserToken> findAllActiveByUserId(@Param("userId") Long userId);
}