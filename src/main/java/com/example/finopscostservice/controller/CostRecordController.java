package com.example.finopscostservice.controller;

import com.example.finopscostservice.dto.CostRecordRequest;
import com.example.finopscostservice.dto.CostRecordResponse;
import com.example.finopscostservice.service.CostRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.finopscostservice.dto.TotalCostSummaryResponse;
import org.springframework.format.annotation.DateTimeFormat;
// ... other imports

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cost-records")
public class CostRecordController {

    private final CostRecordService service;

    public CostRecordController(CostRecordService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CostRecordResponse> create(@Valid @RequestBody CostRecordRequest request) {
        CostRecordResponse created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CostRecordResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<CostRecordResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/summary/total")
    public ResponseEntity<TotalCostSummaryResponse> getTotalCost(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(required = false) String cloudProvider,
            @RequestParam(required = false) String environment
    ) {
        var total = service.getTotalCost(fromDate, toDate, cloudProvider, environment);

        TotalCostSummaryResponse response = new TotalCostSummaryResponse();
        response.setFromDate(fromDate);
        response.setToDate(toDate);
        response.setCloudProvider(cloudProvider);
        response.setEnvironment(environment);
        response.setTotalCost(total);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CostRecordResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody CostRecordRequest request
    ) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}