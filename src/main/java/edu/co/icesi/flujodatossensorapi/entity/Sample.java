package edu.co.icesi.flujodatossensorapi.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "sample")
public class Sample {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private double samplingRate;
    private long timestamp;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @JsonIgnore
    @OneToMany(mappedBy = "sample")
    private List<RawData>  sensorData;

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSamplingRate() {
        return samplingRate;
    }

    public void setSamplingRate(double samplingRate) {
        this.samplingRate = samplingRate;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public List<RawData> getSensorData() {
        return sensorData;
    }

    public void setSensorData(List<RawData> sensorData) {
        this.sensorData = sensorData;
    }
}
