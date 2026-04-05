package com.FinanceDashboardSystem.FinanceDashboardSystem.Mapper;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.CreateUserDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.UserResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Role;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;

public class UserMapper {
    public static User toEntity(CreateUserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        if (dto.getRole() != null) {
            user.setRole(Role.valueOf(dto.getRole()));
        }

        return user;
    }

    public static UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        dto.setIsActive(user.isIsActive());
        return dto;
    }
}
