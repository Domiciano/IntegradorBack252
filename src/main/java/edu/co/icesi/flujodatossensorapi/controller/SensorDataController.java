package edu.co.icesi.flujodatossensorapi.controller;

import edu.co.icesi.flujodatossensorapi.entity.MQTTData;
import edu.co.icesi.flujodatossensorapi.entity.RawData;
import edu.co.icesi.flujodatossensorapi.entity.Sample;
import edu.co.icesi.flujodatossensorapi.repo.MQTTDataRepo;
import edu.co.icesi.flujodatossensorapi.repo.SampleRepo;
import edu.co.icesi.flujodatossensorapi.repo.SensorDataRepo;
import edu.co.icesi.flujodatossensorapi.util.DFTUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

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
        return ResponseEntity.status(200).body(sensorDataRepo.findBySample_Id(id));
    }

    @GetMapping("/data/sample/{id}/fft")
    public ResponseEntity<?> calculateFourierSpectrumBySampleId(@PathVariable Integer id) {
        List<RawData> list = sensorDataRepo.findBySample_Id(id);
        Double[] ax = list.stream().map(rawData -> rawData.getAz()).toArray(Double[]::new);

        double[] axdouble = new double[ax.length];
        for (int i = 0; i < ax.length; i++) axdouble[i] = ax[i];

        double[] dftAx = DFTUtils.dftSpectrum(axdouble);
        double[] freqsAx = DFTUtils.dftFreq(axdouble, 20);

        HashMap<String, Object> output = new HashMap<>();
        output.put("spectrum", dftAx);
        output.put("frequency", freqsAx);

        return ResponseEntity.status(200).body(output);
    }

    @PostMapping("/examen")
    public ResponseEntity<?> addSensorData(@RequestBody MQTTData mqttData) {
        mqttDataRepo.save(mqttData);
        return ResponseEntity.status(200).body("Dato almacenados");
    }

    @PostMapping("/sensors")
    public ResponseEntity<?> addSensorData(@RequestBody List<RawData> sensorData) {
        Sample sample = new Sample();
        sample.setSamplingRate(20.0);
        sample.setTimestamp(new Date().getTime());
        sampleRepo.save(sample);

        for (int i = 0; i < sensorData.size(); i++) sensorData.get(i).setSample(sample);

        sensorDataRepo.saveAll(sensorData);
        return ResponseEntity.status(200).body("Datos almacenados");
    }

    @GetMapping("/hello")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.status(200).body("Hello World");
    }

    // NIVEL 1 → Onda cuadrada (200 puntos + ruido)
    @GetMapping("/api/taller6/basic")
    public ResponseEntity<?> getBasicSeries() {
        List<Map<String, Object>> series = new ArrayList<>();
        int totalPoints = 200;
        int period = 20;

        double noiseLevel = 0.2;

        for (int i = 0; i < totalPoints; i++) {
            Map<String, Object> point = new HashMap<>();

            int value = (i / period) % 2 == 0 ? 1 : 0;
            double noise = (Math.random() - 0.5) * noiseLevel;

            point.put("x", i + 1);
            point.put("y", value + noise);

            series.add(point);
        }

        return ResponseEntity.status(200).body(series);
    }

    // NIVEL 2 → Onda senoidal (200 puntos + ruido)
    @GetMapping("/api/taller6/intermediate")
    public ResponseEntity<?> getIntermediateSeries() {
        List<Map<String, Object>> seriesList = new ArrayList<>();
        int totalPoints = 200;

        double noiseLevel = 0.15;

        for (int i = 0; i < totalPoints; i++) {
            Map<String, Object> point = new HashMap<>();

            double angle = (i / (double) totalPoints) * (2 * Math.PI * 5);
            double amplitude = Math.sin(angle);
            double noise = (Math.random() - 0.5) * noiseLevel;

            point.put("time", i * 50);
            point.put("amplitude", amplitude + noise);

            seriesList.add(point);
        }

        Map<String, Object> wrapper1 = new HashMap<>();
        wrapper1.put("series", seriesList);

        Map<String, Object> wrapper2 = new HashMap<>();
        wrapper2.put("data", wrapper1);

        return ResponseEntity.status(200).body(wrapper2);
    }

    // NIVEL 3 → Onda diente de sierra (200 puntos + ruido)
    @GetMapping("/api/taller6/advanced")
    public ResponseEntity<?> getAdvancedSeries() {
        List<Integer> timestamps = new ArrayList<>();
        List<Double> readings = new ArrayList<>();

        int totalPoints = 200;
        int ts = 1000;
        double noiseLevel = 0.2;

        for (int i = 0; i < totalPoints; i++) {
            double base = (i % 50) / 50.0;
            double noise = (Math.random() - 0.5) * noiseLevel;

            timestamps.add(ts);
            readings.add(base + noise);

            ts += 20;
        }

        Map<String, Object> meta = new HashMap<>();
        meta.put("samplingRate", 250);
        meta.put("unit", "mV");

        Map<String, Object> values = new HashMap<>();
        values.put("timestamps", timestamps);
        values.put("readings", readings);

        Map<String, Object> response = new HashMap<>();
        response.put("meta", meta);
        response.put("values", values);

        return ResponseEntity.status(200).body(response);
    }
}
