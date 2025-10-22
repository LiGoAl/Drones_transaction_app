package com.example.drone_app.controllers;

import com.example.drone_app.models.Drone;
import com.example.drone_app.services.KafkaProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drones")
@Validated
@RequiredArgsConstructor
public class DroneController {
    private final KafkaProducerService kafkaProducerService;

    @PostMapping
    public ResponseEntity<String> createDrone(@Valid @RequestBody Drone drone) {
        kafkaProducerService.sendMessage("drones_topic" ,drone);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
