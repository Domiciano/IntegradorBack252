package edu.co.icesi.flujodatossensorapi.controller;

import edu.co.icesi.flujodatossensorapi.entity.RawData;
import edu.co.icesi.flujodatossensorapi.entity.Sample;
import edu.co.icesi.flujodatossensorapi.repo.SensorDataRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Random;

@RestController
public class HealthCheckController {

    @Autowired
    SensorDataRepo sensorDataRepo;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.status(200).body(
                Map.of("status", "UP")
        );
    }
}
