package com.example.firstproject.dto;

public record PredictRequest(
        int cylinders,
        double displacement,
        double horsepower,
        double weight,
        double acceleration,
        int model_year,
        int origin_1,
        int origin_2,
        int origin_3
) {
}