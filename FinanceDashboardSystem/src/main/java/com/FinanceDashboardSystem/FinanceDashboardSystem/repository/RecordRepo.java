package com.FinanceDashboardSystem.FinanceDashboardSystem.repository;

import com.FinanceDashboardSystem.FinanceDashboardSystem.Enum.RecordType;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.FinancialRecord;
import com.FinanceDashboardSystem.FinanceDashboardSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface RecordRepo extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByUser(User user);
    List<FinancialRecord> findByTypeAndUser(RecordType type, User user);
}
