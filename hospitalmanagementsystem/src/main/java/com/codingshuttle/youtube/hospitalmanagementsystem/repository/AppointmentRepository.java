package com.codingshuttle.youtube.hospitalmanagementsystem.repository;

import com.codingshuttle.youtube.hospitalmanagementsystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}