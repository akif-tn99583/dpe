package com.example.dpe.scoring.components;

import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;
import com.example.dpe.scoring.DriverScoreComponent;
import org.springframework.stereotype.Component;

@Component
public class PerformanceScore implements DriverScoreComponent {

    @Override
    public double score(Driver driver, RideRequest request) {
        double acceptRate = driver.getAcceptanceRate(); // e.g., 0.92

        // Normalize within an expected business range (say, 60% to 100%)
        double minThreshold = 0.6;
        double normalized = (acceptRate - minThreshold) / (1.0 - minThreshold);
        return Math.max(0.0, Math.min(normalized, 1.0)); // clamp to [0,1]
    }

    @Override
    public String name() {
        return "performance";
    }
}

