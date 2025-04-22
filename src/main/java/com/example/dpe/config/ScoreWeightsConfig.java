package com.example.dpe.config;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "score.weights")
public class ScoreWeightsConfig {

    private Map<String, Double> weights = new HashMap<>();

    @PostConstruct
    public void logWeights() {
        System.out.println("Loaded scoring weights:");
        weights.forEach((k, v) -> System.out.println(" - " + k + ": " + v));
        weights.put("proximity",0.4);
        weights.put("performance",0.4);
        weights.put("rating",0.2);
    }

    public double getWeight(String name) {
        return weights.getOrDefault(name, 0.0);
    }

    public void setWeights(Map<String, Double> weights) {
        this.weights = weights;
    }
}

