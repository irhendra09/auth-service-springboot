package com.hendra.authservicespringboot.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Table(name = "m_user")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(nullable = false)
    private String fullName;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private boolean enable;
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant cratedAt;
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updateAt;

    @OneToOne
    private UserCredential userCredential;
}
