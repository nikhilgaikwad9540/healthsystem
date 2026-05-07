package com.health.controller;

import com.health.model.Appointment;
import com.health.model.Doctor;
import com.health.service.AppointmentService;
import com.health.service.DoctorService;
import com.health.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private PatientService patientService;

    // Admin dashboard
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("totalAppointments", appointmentService.getTotalAppointments());
        model.addAttribute("pendingCount", appointmentService.getPendingCount());
        model.addAttribute("confirmedCount", appointmentService.getConfirmedCount());
        model.addAttribute("totalPatients", patientService.getTotalPatients());
        model.addAttribute("totalDoctors", doctorService.getTotalDoctors());
        model.addAttribute("recentAppointments", appointmentService.getAllAppointments());
        return "admin/dashboard";
    }

    // Manage all appointments
    @GetMapping("/appointments")
    public String allAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getAllAppointments());
        return "admin/appointments";
    }

    // Confirm appointment
    @PostMapping("/appointments/{id}/confirm")
    public String confirmAppointment(@PathVariable Long id, RedirectAttributes ra) {
        appointmentService.confirmAppointment(id);
        ra.addFlashAttribute("success", "Appointment confirmed.");
        return "redirect:/admin/appointments";
    }

    // Complete appointment
    @PostMapping("/appointments/{id}/complete")
    public String completeAppointment(@PathVariable Long id, RedirectAttributes ra) {
        appointmentService.completeAppointment(id);
        ra.addFlashAttribute("success", "Appointment marked as completed.");
        return "redirect:/admin/appointments";
    }

    // Cancel appointment (admin)
    @PostMapping("/appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id, RedirectAttributes ra) {
        appointmentService.cancelAppointment(id);
        ra.addFlashAttribute("success", "Appointment cancelled.");
        return "redirect:/admin/appointments";
    }

    // Manage doctors
    @GetMapping("/doctors")
    public String manageDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("doctor", new Doctor());
        return "admin/doctors";
    }

    // Add new doctor
    @PostMapping("/doctors/add")
    public String addDoctor(@ModelAttribute Doctor doctor, RedirectAttributes ra) {
        doctorService.addDoctor(doctor);
        ra.addFlashAttribute("success", "Doctor added successfully!");
        return "redirect:/admin/doctors";
    }

    // Deactivate doctor
    @PostMapping("/doctors/{id}/deactivate")
    public String deactivateDoctor(@PathVariable Long id, RedirectAttributes ra) {
        doctorService.deactivateDoctor(id);
        ra.addFlashAttribute("success", "Doctor deactivated.");
        return "redirect:/admin/doctors";
    }

    // Manage patients
    @GetMapping("/patients")
    public String managePatients(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "admin/patients";
    }
}
