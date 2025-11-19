package com.example.finopscostservice.dto;

import com.example.finopscostservice.model.CostRecord;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CostRecordResponse {

    private Long id;
    private String cloudProvider;
    private String serviceName;
    private String environment;
    private LocalDate usageDate;
    private BigDecimal costAmount;
    private String currency;
    private String projectCode;

    // --- getters & setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCloudProvider() {
        return cloudProvider;
    }

    public void setCloudProvider(String cloudProvider) {
        this.cloudProvider = cloudProvider;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public LocalDate getUsageDate() {
        return usageDate;
    }

    public void setUsageDate(LocalDate usageDate) {
        this.usageDate = usageDate;
    }

    public BigDecimal getCostAmount() {
        return costAmount;
    }

    public void setCostAmount(BigDecimal costAmount) {
        this.costAmount = costAmount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    // --- mapper from entity ---

    public static CostRecordResponse fromEntity(CostRecord entity) {
        CostRecordResponse dto = new CostRecordResponse();
        dto.setId(entity.getId());
        dto.setCloudProvider(entity.getCloudProvider());
        dto.setServiceName(entity.getServiceName());
        dto.setEnvironment(entity.getEnvironment());
        dto.setUsageDate(entity.getUsageDate());
        dto.setCostAmount(entity.getCostAmount());
        dto.setCurrency(entity.getCurrency());
        dto.setProjectCode(entity.getProjectCode());
        return dto;
    }
}