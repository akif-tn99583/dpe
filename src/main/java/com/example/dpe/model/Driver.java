package com.example.dpe.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Driver {

    @Id
    private Long id;
    private String name;
    private double lat;
    private double lng;
    private double rating; // average rating (e.g., 4.7)
    private double acceptanceRate; // 0.0 to 1.0

}
