package com.app.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Repository;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(    unique = true)
    private String username;
    private String password;

    @Column(name = "is_enabled")
    private boolean isEnabled;

    @Column(name = "is_account_non_expired")
    private boolean accountNonExpired;
    @Column(name = "is_account_non_locked")
    private boolean accountNonLocked;
    @Column(name = "is_credentials_non_expired")
    private boolean credentialsNonExpired;

}
