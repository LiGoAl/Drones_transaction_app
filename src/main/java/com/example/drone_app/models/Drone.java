package com.example.drone_app.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Setter
@Getter
public class Drone {
    @NotBlank(message = "Model can't be empty")
    private String model;
    @NotNull(message = "Velocity can't be empty")
    private BigDecimal velocity;
    @NotBlank(message = "Coordinates can't be empty")
    private String coordinates;
    @NotNull(message = "Height can't be empty")
    private BigDecimal height;
    @NotBlank(message = "Revealed by what? This field can't be empty")
    private String revealedBy;
}
