package edu.co.icesi.flujodatossensorapi.controller;

import edu.co.icesi.flujodatossensorapi.entity.MQTTData;
import edu.co.icesi.flujodatossensorapi.entity.RawData;
import edu.co.icesi.flujodatossensorapi.entity.Sample;
import edu.co.icesi.flujodatossensorapi.repo.MQTTDataRepo;
import edu.co.icesi.flujodatossensorapi.repo.SampleRepo;
import edu.co.icesi.flujodatossensorapi.repo.SensorDataRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin
public class SensorDataController {

    @Autowired
    private SensorDataRepo sensorDataRepo;

    @Autowired
    private SampleRepo sampleRepo;

    @Autowired
    private MQTTDataRepo mqttDataRepo;

    @GetMapping("/data/sample/{id}")
    public ResponseEntity<?> findBySampleId(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(
                sensorDataRepo.findBySample_Id(id)
        );
    }

    @PostMapping("/examen")
    public ResponseEntity<?> addSensorData(@RequestBody MQTTData mqttData) {
        mqttDataRepo.save(mqttData);
        return ResponseEntity.status(200).body("Dato almacenados");
    }

    //Enviar un ArrayList de datos y almacenlos en la base de datos
    @PostMapping("/sensors")
    public ResponseEntity<?> addSensorData(@RequestBody List<RawData> sensorData) {
        //Creamos la instacia de la muestra
        Sample sample = new Sample();
        sample.setSamplingRate(20.0);
        sample.setTimestamp(new Date().getTime());
        sampleRepo.save(sample);

        for(int i=0;i<sensorData.size();i++) {
            sensorData.get(i).setSample(sample);
        }
        sensorDataRepo.saveAll(sensorData);
        return ResponseEntity.status(200).body("Datos almacenados");
    }

    //http://192.168.131.177:8080/hello
    @GetMapping("/hello")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.status(200).body("Hello World");
    }

}
