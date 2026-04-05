package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RecordResponseDTO {
    private Long id;
    private Double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String notes;

    private Long userId;
}
