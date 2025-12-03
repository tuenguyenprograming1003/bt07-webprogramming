package com.tue.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;
    private String password;
    private String phone;
    private String fullName;
    private String email;
    private Boolean admin;
    private Boolean active;
    private String images;

    @OneToMany(mappedBy = "user")
    private List<com.tue.entity.CategoryEntity> categories = new ArrayList<>();
}

