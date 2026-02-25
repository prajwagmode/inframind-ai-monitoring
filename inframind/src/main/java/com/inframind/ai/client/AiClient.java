package com.inframind.ai.client;

import com.inframind.dto.AiPredictionRequest;
import com.inframind.dto.PredictionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${ai.base-url}")
    private String baseUrl;

    public PredictionResponse predict(AiPredictionRequest request) {
        String url = baseUrl + "/predict";

        return restTemplate.postForObject(
                url,
                request,
                PredictionResponse.class
        );
    }
}