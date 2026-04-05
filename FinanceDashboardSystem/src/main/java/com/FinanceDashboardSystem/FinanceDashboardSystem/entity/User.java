package com.FinanceDashboardSystem.FinanceDashboardSystem.entity;

import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue
    private Long id;
    @NonNull
    private String name;
    @Email
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    private  boolean IsActive;
    public User() {
    }

}
