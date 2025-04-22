package com.example.dpe.scoring.components;

import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;
import com.example.dpe.scoring.DriverScoreComponent;
import org.springframework.stereotype.Component;

@Component
public class RatingScore implements DriverScoreComponent {

    @Override
    public double score(Driver driver, RideRequest request) {
        double rating = driver.getRating(); // e.g., 4.5 out of 5
        return Math.min(rating / 5.0, 1.0); // normalize to 0–1
    }

    @Override
    public String name() {
        return "rating";
    }
}

