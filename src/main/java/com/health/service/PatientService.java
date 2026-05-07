package com.health.service;

import com.health.model.Patient;
import com.health.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Register a new patient
    public Patient registerPatient(Patient patient) {
        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }
        // Encode password before saving
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        patient.setRole("PATIENT");
        return patientRepository.save(patient);
    }

    // Find patient by email
    public Optional<Patient> findByEmail(String email) {
        return patientRepository.findByEmail(email);
    }

    // Find patient by ID
    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    // Update patient profile
    public Patient updatePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Get all patients (admin use)
    public java.util.List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public long getTotalPatients() {
        return patientRepository.count();
    }
}
