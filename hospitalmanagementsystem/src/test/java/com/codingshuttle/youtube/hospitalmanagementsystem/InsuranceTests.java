package com.codingshuttle.youtube.hospitalmanagementsystem;

import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Insurance;
import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Patient;
import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Appointment;
import com.codingshuttle.youtube.hospitalmanagementsystem.service.AppointmentService;
import com.codingshuttle.youtube.hospitalmanagementsystem.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {
    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance =Insurance.builder()
                    .policyNumber("HDFC_1234")
                .provider("Hdfc")
            .validUntil(LocalDate.of(2030, 12,12)).build();
       Patient patient= insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println(patient);
        var newPatient = insuranceService.disassociateInsuranceFromPatient(patient.getId());
        System.out.println(newPatient);
    }
    @Test
    public void testCreateAppointment(){
            Appointment appointment= Appointment.builder()
                    .appointmentTime(LocalDateTime.of(2025,11,1,14,10))
                    .reason("Cancer")
                    .build();
      var newAppointment= appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);

        var updatedAppointment=appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(),3L);
        System.out.println(updatedAppointment);
    }
}
