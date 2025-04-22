package com.example.dpe.model;

import lombok.Data;

@Data
public class RideRequest {

    private double pickupLat;
    private double pickupLng;

    // Add more fields later (user rating, ride type, etc.)
}
