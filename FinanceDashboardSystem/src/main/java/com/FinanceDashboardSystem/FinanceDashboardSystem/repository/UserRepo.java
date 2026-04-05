package com.FinanceDashboardSystem.FinanceDashboardSystem.repository;

import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<User , Long > {
    boolean existsByName(String name);

    boolean existsByEmail(String email);
    
    Optional<User> findByEmailIgnoreCase(String email);

    Optional<User> findByEmail(String name);
}
