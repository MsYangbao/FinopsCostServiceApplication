package com.example.finopscostservice.service;

import com.example.finopscostservice.dto.CostRecordRequest;
import com.example.finopscostservice.repository.CostRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest   // <-- IMPORTANT: uses Spring Boot test context
class CostRecordServiceTest {

    @Autowired      // <-- IMPORTANT: let Spring inject this
    private CostRecordService service;

    @Autowired      // <-- IMPORTANT: let Spring inject this
    private CostRecordRepository repository;

    @Test
    void getTotalCost_shouldSumWithinDateRange() {
        repository.deleteAll(); // if this is null, Spring didn't inject

        // record 1
        CostRecordRequest r1 = new CostRecordRequest();
        r1.setCloudProvider("AWS");
        r1.setServiceName("EC2");
        r1.setEnvironment("PROD");
        r1.setUsageDate(LocalDate.of(2025, 1, 1));
        r1.setCostAmount(new BigDecimal("10.00"));
        r1.setCurrency("USD");
        service.create(r1);

        // record 2
        CostRecordRequest r2 = new CostRecordRequest();
        r2.setCloudProvider("AWS");
        r2.setServiceName("S3");
        r2.setEnvironment("PROD");
        r2.setUsageDate(LocalDate.of(2025, 1, 2));
        r2.setCostAmount(new BigDecimal("5.50"));
        r2.setCurrency("USD");
        service.create(r2);

        // record outside range
        CostRecordRequest r3 = new CostRecordRequest();
        r3.setCloudProvider("AWS");
        r3.setServiceName("RDS");
        r3.setEnvironment("PROD");
        r3.setUsageDate(LocalDate.of(2024, 12, 31));
        r3.setCostAmount(new BigDecimal("99.99"));
        r3.setCurrency("USD");
        service.create(r3);

        var total = service.getTotalCost(
                LocalDate.of(2025, 1, 1),
                LocalDate.of(2025, 1, 31),
                "AWS",
                "PROD"
        );

        assertEquals(new BigDecimal("15.50"), total);
    }
}