package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user;

import lombok.Data;

@Data
public class UpdateUserDTO {
    private String name;
    private String role;
    private Boolean IsActive;
}
