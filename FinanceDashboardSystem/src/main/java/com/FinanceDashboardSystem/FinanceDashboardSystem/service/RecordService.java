package com.FinanceDashboardSystem.FinanceDashboardSystem.service;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.CreateRecordDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.RecordResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.UpdateRecordDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import com.FinanceDashboardSystem.FinanceDashboardSystem.Mapper.RecordMapper;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.FinancialRecord;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import com.FinanceDashboardSystem.FinanceDashboardSystem.repository.RecordRepo;
import com.FinanceDashboardSystem.FinanceDashboardSystem.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecordService {
  private final UserRepo userRepo;
  private final RecordRepo recordRepo;

    public RecordService(UserRepo userRepo, RecordRepo recordRepo) {
        this.userRepo = userRepo;
        this.recordRepo = recordRepo;
    }

    public RecordResponseDTO createRecord(CreateRecordDTO dto, String name) {
        User user = userRepo.findByEmail(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        FinancialRecord record = RecordMapper.toEntity(dto, user);

        return RecordMapper.toDTO(recordRepo.save(record));
    }

    public List<RecordResponseDTO> getMyRecords(String name) {
        User user = userRepo.findByEmail(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return recordRepo.findByUser(user)
                .stream()
                .map(RecordMapper::toDTO)
                .collect(Collectors.toList());
    }

    public RecordResponseDTO updateRecord(Long id, UpdateRecordDTO dto, String name) {
        FinancialRecord record = recordRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        // Update fields
        if (dto.getAmount() != null) {
            try {
                record.setAmount(Double.parseDouble(dto.getAmount()));
            } catch (Exception e) {
                throw new RuntimeException("Invalid amount format");
            }
        }

        if (dto.getType() != null) {
            record.setType(dto.getType());
        }

        if (dto.getCategory() != null) record.setCategory(dto.getCategory());

        if (dto.getDate() != null) record.setDate(dto.getDate());

        if (dto.getNotes() != null) record.setNotes(dto.getNotes());

        return RecordMapper.toDTO(recordRepo.save(record));
    }

    public void deleteRecord(Long id) {

        if (!recordRepo.existsById(id)) {
            throw new RuntimeException("Record not found");
        }

        recordRepo.deleteById(id);
    }

    public List<RecordResponseDTO> filterRecords(String name, String type, String category) {
        User user = userRepo.findByEmail(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<FinancialRecord> records = recordRepo.findByUser(user);

        return records.stream()
                .filter(r -> type == null || r.getType().name().equalsIgnoreCase(type))
                .filter(r -> category == null ||
                        r.getCategory().name().equalsIgnoreCase(category)
                )
                .map(RecordMapper::toDTO)
                .collect(Collectors.toList());
    }
}
