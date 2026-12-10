package com.learning.devpilot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@RequiredArgsConstructor
@Getter
@Setter
@Table(name = "app_users")
@Builder
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "github_id", unique = true,nullable = false)
    private Long githubId;

    @Column(name = "github_username",unique = true,nullable = false)
    private String githubUsername;

    @Column(name = "display_name",length = 500,nullable = false)
    private String displayName;

    @Column(name = "avtar_url",length = 500)
    private String avtarURL;

    @Column(name="access_token",nullable = false,columnDefinition ="TEXT")
    private String accessToken;

    @Column(name="token_scope",length = 500,nullable = false)
    private String tokenScope;

    @CreationTimestamp
    @Column(name="created_at",updatable = false,nullable = false)
    private Instant createdAt;

}
