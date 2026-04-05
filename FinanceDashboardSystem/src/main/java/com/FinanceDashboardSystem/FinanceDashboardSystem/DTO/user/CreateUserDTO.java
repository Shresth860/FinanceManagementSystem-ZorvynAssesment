package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUserDTO {
    @NotBlank
    private String name;
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    private String role; // VIEWER / ANALYST / ADMIN
}
