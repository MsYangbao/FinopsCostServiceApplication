package com.example.finopscostservice;

import com.example.finopscostservice.dto.CostRecordRequest;
import com.example.finopscostservice.service.CostRecordService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class FinopsCostServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinopsCostServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner demoData(CostRecordService service) {
        return args -> {
            CostRecordRequest req = new CostRecordRequest();
            req.setCloudProvider("AWS");
            req.setServiceName("EC2");
            req.setEnvironment("PROD");
            req.setUsageDate(LocalDate.now());
            req.setCostAmount(new BigDecimal("12.34"));
            req.setCurrency("USD");
            req.setProjectCode("PROJECT-TEST");

            service.create(req);
        };
    }
}
