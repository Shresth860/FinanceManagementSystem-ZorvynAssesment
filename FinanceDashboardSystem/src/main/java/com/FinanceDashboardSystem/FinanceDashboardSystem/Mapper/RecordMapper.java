package com.FinanceDashboardSystem.FinanceDashboardSystem.Mapper;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.CreateRecordDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.RecordResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.Category;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.FinancialRecord;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;

import java.time.LocalDate;

public class RecordMapper {
    public static FinancialRecord toEntity(CreateRecordDTO dto, User user) {
        FinancialRecord record = new FinancialRecord();
        record.setAmount(dto.getAmount());
        record.setType(RecordType.valueOf(dto.getType().toUpperCase()));
        record.setCategory(Category.valueOf(dto.getCategory()));
        record.setDate(dto.getDate() != null ? dto.getDate() : LocalDate.now());
        record.setNotes(dto.getNotes());
        record.setUser(user);
        return record;
    }

    public static RecordResponseDTO toDTO(FinancialRecord record) {
        RecordResponseDTO dto = new RecordResponseDTO();
        dto.setId(record.getId());
        dto.setAmount(record.getAmount());
        dto.setType(record.getType().name());
        dto.setCategory(String.valueOf(record.getCategory()));
        dto.setDate(record.getDate());
        dto.setNotes(record.getNotes());
        if (record.getUser() != null) {
            dto.setUserId(record.getUser().getId());
        }
        return dto;
    }
}
