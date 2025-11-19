package com.example.finopscostservice.service;

import com.example.finopscostservice.dto.CostRecordRequest;
import com.example.finopscostservice.dto.CostRecordResponse;
import com.example.finopscostservice.model.CostRecord;
import com.example.finopscostservice.repository.CostRecordRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class CostRecordService {

    private final CostRecordRepository repository;
    private final Counter costRecordsCreatedCounter;

    public CostRecordService(CostRecordRepository repository, MeterRegistry meterRegistry) {
        this.repository = repository;
        this.costRecordsCreatedCounter = Counter
                .builder("finops.cost_records.created")
                .description("Number of cost records created")
                .register(meterRegistry);
    }

    public CostRecordResponse create(CostRecordRequest request) {
        CostRecord entity = new CostRecord();
        entity.setCloudProvider(request.getCloudProvider());
        entity.setServiceName(request.getServiceName());
        entity.setEnvironment(request.getEnvironment());
        entity.setUsageDate(request.getUsageDate());
        entity.setCostAmount(request.getCostAmount());
        entity.setCurrency(request.getCurrency());
        entity.setProjectCode(request.getProjectCode());

        CostRecord saved = repository.save(entity);
        // increment metric
        costRecordsCreatedCounter.increment();
        return CostRecordResponse.fromEntity(saved);
    }

    public CostRecordResponse getById(Long id) {
        CostRecord entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("CostRecord not found: " + id));
        return CostRecordResponse.fromEntity(entity);
    }

    public List<CostRecordResponse> findAll() {
        return repository.findAll().stream()
                .map(CostRecordResponse::fromEntity)
                .toList();
    }

    public BigDecimal getTotalCost(LocalDate from, LocalDate to,
                                   String cloudProvider, String environment) {

        // Simple version: load all and filter in memory.
        // Later you can optimize with custom queries.
        return repository.findAll().stream()
                .filter(r -> !r.getUsageDate().isBefore(from) && !r.getUsageDate().isAfter(to))
                .filter(r -> cloudProvider == null || cloudProvider.equalsIgnoreCase(r.getCloudProvider()))
                .filter(r -> environment == null || environment.equalsIgnoreCase(r.getEnvironment()))
                .map(CostRecord::getCostAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // TODO later: update, delete, filtered search, summaries
    public CostRecordResponse update(Long id, CostRecordRequest request) {
        CostRecord entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("CostRecord not found: " + id));

        entity.setCloudProvider(request.getCloudProvider());
        entity.setServiceName(request.getServiceName());
        entity.setEnvironment(request.getEnvironment());
        entity.setUsageDate(request.getUsageDate());
        entity.setCostAmount(request.getCostAmount());
        entity.setCurrency(request.getCurrency());
        entity.setProjectCode(request.getProjectCode());

        CostRecord saved = repository.save(entity);
        return CostRecordResponse.fromEntity(saved);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("CostRecord not found: " + id);
        }
        repository.deleteById(id);
    }
}