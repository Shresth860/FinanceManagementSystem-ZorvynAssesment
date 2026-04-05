package com.FinanceDashboardSystem.FinanceDashboardSystem.service;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.DashboardDTO.DashboardResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.FinancialRecord;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import com.FinanceDashboardSystem.FinanceDashboardSystem.repository.RecordRepo;
import com.FinanceDashboardSystem.FinanceDashboardSystem.repository.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final UserRepo userRepo;
    private final RecordRepo recordRepo;

    public DashboardService(UserRepo userRepo, RecordRepo recordRepo) {
        this.userRepo = userRepo;
        this.recordRepo = recordRepo;
    }

    public DashboardResponseDTO getSummary(String name) {
        User user = userRepo.findByEmail(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        double income = recordRepo. findByTypeAndUser(RecordType.INCOME, user)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();

        double expense = recordRepo. findByTypeAndUser(RecordType.EXPENSE, user)
                .stream().mapToDouble(FinancialRecord::getAmount).sum();

        DashboardResponseDTO dto = new DashboardResponseDTO();
        dto.setTotalIncome(income);
        dto.setTotalExpense(expense);
        dto.setNetBalance(income - expense);

        return dto;
    }
}
