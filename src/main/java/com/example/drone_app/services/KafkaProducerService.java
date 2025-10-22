package com.example.drone_app.services;

import com.example.drone_app.models.Drone;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
    private final KafkaTemplate<String, Drone> kafkaTemplate;

    public void sendMessage(String topic, Drone drone){
        kafkaTemplate.send(topic,drone);
    }
}
