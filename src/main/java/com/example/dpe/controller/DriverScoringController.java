package com.example.dpe.controller;

import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;
import com.example.dpe.scoring.DriverScoringEngine;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rank")
public class DriverScoringController {

    private final DriverScoringEngine scoringEngine;

    public DriverScoringController(DriverScoringEngine scoringEngine) {
        this.scoringEngine = scoringEngine;
    }

    @PostMapping
    public List<ScoredDriver> rankDrivers(
            @RequestBody RankRequest request
    ) {
        return request.getDrivers().stream()
                .map(driver -> {
                    double score = scoringEngine.calculateScore(driver, request.getRideRequest());
                    return new ScoredDriver(driver, score);
                })
                .sorted(Comparator.comparingDouble(ScoredDriver::getScore).reversed())
                .collect(Collectors.toList());
    }

    // Inner classes for DTOs
    public static class RankRequest {
        private List<Driver> drivers;
        private RideRequest rideRequest;

        public List<Driver> getDrivers() {
            return drivers;
        }

        public void setDrivers(List<Driver> drivers) {
            this.drivers = drivers;
        }

        public RideRequest getRideRequest() {
            return rideRequest;
        }

        public void setRideRequest(RideRequest rideRequest) {
            this.rideRequest = rideRequest;
        }
    }

    public static class ScoredDriver {
        private Driver driver;
        private double score;

        public ScoredDriver(Driver driver, double score) {
            this.driver = driver;
            this.score = score;
        }

        public Driver getDriver() {
            return driver;
        }

        public double getScore() {
            return score;
        }
    }
}
