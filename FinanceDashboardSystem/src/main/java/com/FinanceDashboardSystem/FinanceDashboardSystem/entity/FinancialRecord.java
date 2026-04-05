package com.FinanceDashboardSystem.FinanceDashboardSystem.entity;

import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Category;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class FinancialRecord {
    @Id
    @GeneratedValue
    private Long id;

    private double amount;

    @Enumerated(EnumType.STRING)
    private RecordType type;

    @Enumerated(EnumType.STRING)
    private Category category;
    private LocalDate date;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
