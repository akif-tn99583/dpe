package com.example.dpe.scoring;

import com.example.dpe.config.ScoreWeightsConfig;
import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DriverScoringEngine {

    private final List<DriverScoreComponent> components;
    private final ScoreWeightsConfig weights;

    @Autowired
    public DriverScoringEngine(List<DriverScoreComponent> components, ScoreWeightsConfig weights) {
        this.components = components;
        this.weights = weights;
    }

    public double calculateScore(Driver driver, RideRequest request) {
        double score = 0.0;

        for (DriverScoreComponent component : components) {
            double weight = weights.getWeight(component.name());
            double value = component.score(driver, request);
            score += weight * value;
            System.out.println("RatingScore for driver " + driver.getId() + ": " + driver.getRating() + " " + component.name() + " " + weight + " " + value + " = " + score);

        }

        return score;
    }
}
