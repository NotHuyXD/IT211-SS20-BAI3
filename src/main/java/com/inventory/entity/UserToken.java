package com.inventory.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "user_tokens")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 512, unique = true)
    private String accessToken;

    @Column(nullable = false, length = 512, unique = true)
    private String refreshToken;

    @Builder.Default
    private boolean isRevoked = false;

    @Builder.Default
    private boolean isExpired = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;
}