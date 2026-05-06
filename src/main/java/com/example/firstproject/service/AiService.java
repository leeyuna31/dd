package com.example.firstproject.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.firstproject.dto.PredictRequest;
import com.example.firstproject.dto.PredictResponse;

@Service
public class AiService {

    private final RestClient restClient;

    public AiService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8000")
                .build();
    }

    public PredictResponse predict(PredictRequest request) {
        return restClient.post()
                .uri("/predict")
                .body(request)
                .retrieve()
                .body(PredictResponse.class);
    }
}