package com.FinanceDashboardSystem.FinanceDashboardSystem.controller;

import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.CreateRecordDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.RecordResponseDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.DTO.FinanceRecord.UpdateRecordDTO;
import com.FinanceDashboardSystem.FinanceDashboardSystem.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {
   private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ANALYST')")
    public ResponseEntity<RecordResponseDTO> createRecord(
            @Valid @RequestBody CreateRecordDTO dto,
            Authentication auth) {

        return ResponseEntity.status(201)
                .body((RecordResponseDTO) recordService.createRecord(dto, auth.getName()));
    }

    // Get My Records
    @GetMapping("/me")
    public ResponseEntity<List<RecordResponseDTO>> getMyRecords(Authentication auth) {
        return ResponseEntity.ok((List<RecordResponseDTO>) recordService.getMyRecords(auth.getName()));
    }

    // Update Record (ADMIN only)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RecordResponseDTO> updateRecord(
            @PathVariable Long id,
            @RequestBody UpdateRecordDTO dto,
            Authentication auth) {

        return ResponseEntity.ok(recordService.updateRecord(id, dto, auth.getName()));
    }

    //  Delete Record (ADMIN only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteRecord(@PathVariable Long id) {

        recordService.deleteRecord(id);
        return ResponseEntity.ok("Record deleted successfully");
    }

    //  Filter Records (type, category)
    @GetMapping
    public ResponseEntity<List<RecordResponseDTO>> filterRecords(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            Authentication auth) {

        return ResponseEntity.ok(
                recordService.filterRecords(auth.getName(), type, category)
        );
    }
}
