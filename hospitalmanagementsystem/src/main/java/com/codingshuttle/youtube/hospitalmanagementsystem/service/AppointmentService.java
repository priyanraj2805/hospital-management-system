package com.codingshuttle.youtube.hospitalmanagementsystem.service;

import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Patient;
import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Appointment;
import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Doctor;
import com.codingshuttle.youtube.hospitalmanagementsystem.repository.AppointmentRepository;
import com.codingshuttle.youtube.hospitalmanagementsystem.repository.DoctorRepository;
import com.codingshuttle.youtube.hospitalmanagementsystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
@Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient= patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null)throw new IllegalArgumentException("Appointment should not have");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);
    }
    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
    Appointment appointment= appointmentRepository.findById(appointmentId).orElseThrow();
    Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

    appointment.setDoctor(doctor);
    doctor.getAppointments().add(appointment);

    return appointment;
    }


}
