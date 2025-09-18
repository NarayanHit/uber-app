package com.parctice.project.uber.uber_app.entities;

import com.parctice.project.uber.uber_app.entities.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Table(name= "app_user")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    @ElementCollection(fetch = FetchType.LAZY)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "app_user_roles",
            joinColumns = @JoinColumn(name = "app_user_id")
    )
    @Column(name = "role")
    private Set<Role> roles;


}
