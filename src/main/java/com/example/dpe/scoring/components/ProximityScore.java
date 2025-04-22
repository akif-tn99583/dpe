package com.example.dpe.scoring.components;

import com.example.dpe.model.Driver;
import com.example.dpe.model.RideRequest;
import com.example.dpe.scoring.DriverScoreComponent;
import com.example.dpe.utils.GeoUtils;
import org.springframework.stereotype.Component;

@Component
public class ProximityScore implements DriverScoreComponent {

    @Override
    public double score(Driver driver, RideRequest request) {
        double distance = GeoUtils.calculateDistance(driver.getLat(), driver.getLng(),
                request.getPickupLat(), request.getPickupLng());
        double maxRadius = 10_000; // 10 km
        return 1.0 - Math.min(distance / maxRadius, 1.0);
    }

    @Override
    public String name() {
        return "proximity";
    }
}
