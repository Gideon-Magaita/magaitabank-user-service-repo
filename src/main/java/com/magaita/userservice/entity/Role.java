package com.magaita.userservice.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="roles")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="role_name",nullable = false,unique = true)
    private String name;

    @Column(name="created_at")
    private final LocalDateTime createdAt = LocalDateTime.now();

    @Column(name="updated_at")
    private final LocalDateTime updatedAt = LocalDateTime.now();

}
