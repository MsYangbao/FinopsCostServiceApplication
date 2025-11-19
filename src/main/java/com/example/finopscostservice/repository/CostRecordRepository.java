package com.example.finopscostservice.repository; // ← change if needed

import com.example.finopscostservice.model.CostRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CostRecordRepository extends JpaRepository<CostRecord, Long> {

    // Example custom query method – we'll use later
    List<CostRecord> findByCloudProviderAndEnvironmentAndUsageDateBetween(
            String cloudProvider,
            String environment,
            LocalDate from,
            LocalDate to
    );
}