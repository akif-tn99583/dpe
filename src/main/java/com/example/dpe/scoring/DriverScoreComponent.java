package com.example.dpe.scoring;

import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;

public interface DriverScoreComponent {
    double score(Driver driver, RideRequest request);
    String name(); // for logging or breakdown
}

