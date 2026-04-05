package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.DashboardDTO;

import lombok.Data;

import java.util.Map;

@Data
public class DashboardResponseDTO {
    private Double totalIncome;
    private Double totalExpense;
    private Double netBalance;

    private Map<String, Double> categoryWiseTotals;
}
