package com.FinanceDashboardSystem.FinanceDashboardSystem.repository;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.DashboardDTO.DashboardResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.Dashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DashboardRepo extends JpaRepository<Dashboard,Long> {
}
