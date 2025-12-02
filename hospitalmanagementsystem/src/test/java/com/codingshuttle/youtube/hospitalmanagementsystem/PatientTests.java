package com.codingshuttle.youtube.hospitalmanagementsystem;
import com.codingshuttle.youtube.hospitalmanagementsystem.dto.BloodGroupCountResponseEntity;
import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Patient;
import com.codingshuttle.youtube.hospitalmanagementsystem.repository.PatientRepository;
import com.codingshuttle.youtube.hospitalmanagementsystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;
@SpringBootTest
    public class PatientTests{
        @Autowired
        private PatientRepository patientRepository;

        @Autowired
        private PatientService patientService;

    @Test
        public void  testPatientRepository(){
            List<Patient> patientList=patientRepository.findAllPatientWithAppointment();
            System.out.println(patientList);

        }
        @Test
    public void testTransactionMethods(){
//Patient patient = patientRepository.findByName("Aarav Kumar");
//List<Patient>patientList= patientRepository.findByBornAfterDate(LocalDate.of(1993,05,10));
Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(1,2));
            for(Patient patient: patientList){
    System.out.println(patient);
        }
//List<Object[]> bloodGroupList= patientRepository.countEachBloodGroupType();
//   for(Object[] objects:bloodGroupList){
//       System.out.println(objects[0]+" "+objects[1]);
//   }
//   int rowsUpdated = patientRepository.updateNameWithId("Arnav Jha",1L);
//            System.out.println(rowsUpdated);
//            List<BloodGroupCountResponseEntity> bloodGroupList= patientRepository.countEachBloodGroupType();
//for(BloodGroupCountResponseEntity bloodGroupCountResponseEntity:bloodGroupList){
//       System.out.println(bloodGroupCountResponseEntity;
//    }
}}

