package edu.co.icesi.flujodatossensorapi.controller;


import edu.co.icesi.flujodatossensorapi.entity.Sample;
import edu.co.icesi.flujodatossensorapi.repo.SampleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class SampleController {

    @Autowired
    private SampleRepo sampleRepo;

    @GetMapping("/samples/patient/{id}")
    public ResponseEntity<?> getSampleByPatientId(@PathVariable Long id) {
        List<Sample> list = sampleRepo.findByPatient_Id(id);
        return ResponseEntity.status(200).body(list);
    }

}
