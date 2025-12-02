package com.codingshuttle.youtube.hospitalmanagementsystem.service;

import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Patient;
import com.codingshuttle.youtube.hospitalmanagementsystem.repository.PatientRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class PatientService {
private final PatientRepository patientRepository;

@Transactional
public Patient getPatientById(Long id){
Patient p1= patientRepository.findById(id).orElseThrow();
Patient p2=patientRepository.findById(id).orElseThrow();
    System.out.println(p1==p2);
p1.setName("Yoyo");
return p1;

}}
