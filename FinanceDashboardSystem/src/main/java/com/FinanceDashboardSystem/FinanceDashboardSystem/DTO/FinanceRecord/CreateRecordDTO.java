package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateRecordDTO {
    @NotNull
    private Double amount;

    @NotNull
    private String type;

    private String category;

    private LocalDate date;

    private String notes;
}
