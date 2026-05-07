package com.health.service;

import com.health.model.Appointment;
import com.health.model.Doctor;
import com.health.model.Patient;
import com.health.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Book a new appointment
    public Appointment bookAppointment(Patient patient, Doctor doctor,
                                        LocalDate date, LocalTime time, String reason) {
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setReason(reason);
        appointment.setStatus(Appointment.Status.PENDING);
        return appointmentRepository.save(appointment);
    }

    // Get all appointments for a patient
    public List<Appointment> getPatientAppointments(Patient patient) {
        return appointmentRepository.findByPatientOrderByAppointmentDateDesc(patient);
    }

    // Get all appointments (admin)
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllByOrderByAppointmentDateDesc();
    }

    // Get appointment by ID
    public Appointment findById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    // Cancel appointment
    public void cancelAppointment(Long id) {
        Appointment appointment = findById(id);
        appointment.setStatus(Appointment.Status.CANCELLED);
        appointmentRepository.save(appointment);
    }

    // Confirm appointment (admin)
    public void confirmAppointment(Long id) {
        Appointment appointment = findById(id);
        appointment.setStatus(Appointment.Status.CONFIRMED);
        appointmentRepository.save(appointment);
    }

    // Mark as completed (admin)
    public void completeAppointment(Long id) {
        Appointment appointment = findById(id);
        appointment.setStatus(Appointment.Status.COMPLETED);
        appointmentRepository.save(appointment);
    }

    // Stats for admin dashboard
    public long getTotalAppointments() {
        return appointmentRepository.count();
    }

    public long getPendingCount() {
        return appointmentRepository.countByStatus(Appointment.Status.PENDING);
    }

    public long getConfirmedCount() {
        return appointmentRepository.countByStatus(Appointment.Status.CONFIRMED);
    }
}
