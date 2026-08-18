package com.bridgelabz.empcore.service;

import com.bridgelabz.empcore.dto.ExternalEmployeeDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ExternalEmployeeService {

    private final WebClient webClient;

    @Value("${external.employee.api.url}")
    private String externalApiUrl;

    public ExternalEmployeeService(WebClient webClient) {
        this.webClient = webClient;
    }

    public ExternalEmployeeDTO getExternalEmployee(Long employeeId) {

        return webClient
                .get()
                .uri(externalApiUrl + "/users/" + employeeId)
                .retrieve()
                .bodyToMono(ExternalEmployeeDTO.class)
                .block();
    }
}