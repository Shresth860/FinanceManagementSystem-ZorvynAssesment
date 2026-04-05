package com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord;

import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Category;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Role;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateRecordDTO {
    private Long id;
    private String name;
    private String amount;
    private Category category;
    private String notes;
    private LocalDate date;
    private RecordType type;
}
