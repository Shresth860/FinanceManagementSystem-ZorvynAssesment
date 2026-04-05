package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.Authentication;

import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Role;
import lombok.Data;

@Data
public class RegisterDTO {
    private String name;
    private String email;
    private String password;
    private Role role;
}
