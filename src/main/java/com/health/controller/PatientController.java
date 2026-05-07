package com.health.controller;

import com.health.model.Appointment;
import com.health.model.Doctor;
import com.health.model.Patient;
import com.health.service.AppointmentService;
import com.health.service.DoctorService;
import com.health.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
public class PatientController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    // Helper: get logged-in patient
    private Patient getCurrentPatient(Authentication auth) {
        return patientService.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        Patient patient = getCurrentPatient(auth);
        List<Appointment> appointments = appointmentService.getPatientAppointments(patient);
        model.addAttribute("patient", patient);
        model.addAttribute("appointments", appointments);
        model.addAttribute("totalAppointments", appointments.size());
        model.addAttribute("pendingCount",
            appointments.stream().filter(a -> a.getStatus() == Appointment.Status.PENDING).count());
        model.addAttribute("confirmedCount",
            appointments.stream().filter(a -> a.getStatus() == Appointment.Status.CONFIRMED).count());
        return "patient/dashboard";
    }

    // List all doctors
    @GetMapping("/doctors")
    public String listDoctors(Model model,
                               @RequestParam(required = false) String search) {
        List<Doctor> doctors;
        if (search != null && !search.isEmpty()) {
            doctors = doctorService.searchBySpecialization(search);
        } else {
            doctors = doctorService.getAllActiveDoctors();
        }
        model.addAttribute("doctors", doctors);
        model.addAttribute("search", search);
        return "patient/doctors";
    }

    // Book appointment form
    @GetMapping("/book/{doctorId}")
    public String showBookingForm(@PathVariable Long doctorId, Model model) {
        Doctor doctor = doctorService.findById(doctorId);
        model.addAttribute("doctor", doctor);
        model.addAttribute("today", LocalDate.now().toString());
        return "patient/book";
    }

    // Handle appointment booking
    @PostMapping("/book/{doctorId}")
    public String bookAppointment(@PathVariable Long doctorId,
                                   @RequestParam String date,
                                   @RequestParam String time,
                                   @RequestParam(required = false) String reason,
                                   Authentication auth,
                                   RedirectAttributes redirectAttributes) {
        try {
            Patient patient = getCurrentPatient(auth);
            Doctor doctor = doctorService.findById(doctorId);
            LocalDate appointmentDate = LocalDate.parse(date);
            LocalTime appointmentTime = LocalTime.parse(time);

            appointmentService.bookAppointment(patient, doctor, appointmentDate, appointmentTime, reason);
            redirectAttributes.addFlashAttribute("success",
                "Appointment booked successfully with " + doctor.getName() + "!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to book appointment. Please try again.");
        }
        return "redirect:/dashboard";
    }

    // Cancel appointment
    @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id,
                                     Authentication auth,
                                     RedirectAttributes redirectAttributes) {
        try {
            Appointment appointment = appointmentService.findById(id);
            Patient patient = getCurrentPatient(auth);
            // Only the owner can cancel
            if (!appointment.getPatient().getId().equals(patient.getId())) {
                redirectAttributes.addFlashAttribute("error", "Unauthorized action.");
                return "redirect:/dashboard";
            }
            appointmentService.cancelAppointment(id);
            redirectAttributes.addFlashAttribute("success", "Appointment cancelled.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Could not cancel appointment.");
        }
        return "redirect:/dashboard";
    }

    // My appointments page
    @GetMapping("/my-appointments")
    public String myAppointments(Model model, Authentication auth) {
        Patient patient = getCurrentPatient(auth);
        List<Appointment> appointments = appointmentService.getPatientAppointments(patient);
        model.addAttribute("appointments", appointments);
        model.addAttribute("patient", patient);
        return "patient/my-appointments";
    }
}
