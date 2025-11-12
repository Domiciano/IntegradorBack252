package edu.co.icesi.flujodatossensorapi.controller;

import edu.co.icesi.flujodatossensorapi.entity.Patient;
import edu.co.icesi.flujodatossensorapi.repo.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    private PatientRepo patientRepo;

    //GET
    //Rea
    @GetMapping("/all")
    public ResponseEntity<?> getAllPatients() {
        List<Patient> patients = patientRepo.findAll();
        return ResponseEntity.status(200).body(patients);
    }

    //POST
    //Create
    @PostMapping
    public ResponseEntity<?> createPatient(@RequestBody Patient patient) {
        patientRepo.save(patient);
        return ResponseEntity.status(200).body(patient);
    }

    //PUT / PATCH
    //Update

    //DELETE
    //DELETE


}
