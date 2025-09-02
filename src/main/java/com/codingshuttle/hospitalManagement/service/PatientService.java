package com.codingshuttle.hospitalManagement.service;

import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor

public class PatientService {

    private final PatientRepository patientRepository;

//    @Autowired
    @Transactional
    public Patient getPatientById(Long id) {
        Patient p1 = patientRepository.findById(id).orElseThrow();

        Patient p2 = patientRepository.findById(id).orElseThrow();
        System.out.println(p1 ==  p2);

        p1.setName("YOYO");
//        patientRepository.save(p1);

        return p1;

    }
}
