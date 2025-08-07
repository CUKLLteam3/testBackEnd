package com.seniornavi.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "userauth")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class UserAuth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 30)
    private String provider;  // 예: kakao, pass

    @Column(name = "provider_id", nullable = false, length = 100)
    private String providerId;
}





