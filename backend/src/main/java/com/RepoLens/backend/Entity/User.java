package com.RepoLens.backend.Entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 

@Table(name = "users")
@Builder 
public class User {
    @Id 
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.UUID) 
    private UUID id;

    @Column(name = "github_id", nullable = false, unique = true) 
    private Long githubId;

    @Column(name = "display_name", nullable = false, length = 80)
    private String displayName;

    @Column(name = "github_username", nullable = false, length = 80)
    private String githubUsername;

    @Column(name = "avatar_url", length = 480)
    private String avatarUrl;

    @Column(name = "access_token", nullable = false, columnDefinition = "TEXT")
    private String accessToken;

    @Column(name = "token_scope", length = 480)
    private String tokenScope;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist 
    void createdAt() {
        if (createdAt == null){
            createdAt = Instant.now();
        }
    }
    

}
