package com.FinanceDashboardSystem.FinanceDashboardSystem.service;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.CreateUserDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.UpdateUserDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.user.UserResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Role;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Mapper.UserMapper;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import com.FinanceDashboardSystem.FinanceDashboardSystem.repository.UserRepo;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }



    public List<UserResponseDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getCurrentUser(String name) {
        User user = userRepo.findByEmail(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.toDTO(user);
    }

    public UserResponseDTO createUser(@Valid CreateUserDTO dto) {
        User user = UserMapper.toEntity(dto);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return UserMapper.toDTO(userRepo.save(user));
    }

    public UserResponseDTO updateUser(Long id, UpdateUserDTO dto) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getRole() != null) {
            user.setRole(Role.valueOf(dto.getRole().toUpperCase()));
        }

        if (dto.getIsActive() != null) {
            user.setIsActive(dto.getIsActive());
        }

        return UserMapper.toDTO(userRepo.save(user));
    }

    public void deleteUser(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Soft delete
        user.setIsActive(false);

        userRepo.save(user);
    }
}
