package com.health.config;

import com.health.model.Doctor;
import com.health.model.Patient;
import com.health.repository.DoctorRepository;
import com.health.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // Create Admin account if not exists
        if (!patientRepository.existsByEmail("admin@health.com")) {
            Patient admin = new Patient();
            admin.setName("Admin");
            admin.setEmail("admin@health.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ADMIN");
            admin.setPhone("9999999999");
            patientRepository.save(admin);
            System.out.println("✅ Admin account created: admin@health.com / admin123");
        }

        // Seed sample doctors if none exist
        if (doctorRepository.count() == 0) {
            Doctor d1 = new Doctor();
            d1.setName("Dr. Priya Sharma");
            d1.setSpecialization("General Physician");
            d1.setClinicAddress("123 MG Road, Pune");
            d1.setAvailableDays("Mon, Wed, Fri");
            d1.setAvailableTime("10:00 AM - 2:00 PM");
            d1.setPhone("9876543210");
            d1.setBio("15 years of experience in general medicine and primary healthcare.");
            doctorRepository.save(d1);

            Doctor d2 = new Doctor();
            d2.setName("Dr. Rajesh Patil");
            d2.setSpecialization("Pediatrician");
            d2.setClinicAddress("45 FC Road, Pune");
            d2.setAvailableDays("Tue, Thu, Sat");
            d2.setAvailableTime("9:00 AM - 1:00 PM");
            d2.setPhone("9876543211");
            d2.setBio("Specialist in child healthcare with 10 years of experience.");
            doctorRepository.save(d2);

            Doctor d3 = new Doctor();
            d3.setName("Dr. Sunita Kulkarni");
            d3.setSpecialization("Gynecologist");
            d3.setClinicAddress("78 Deccan Gymkhana, Pune");
            d3.setAvailableDays("Mon, Tue, Thu");
            d3.setAvailableTime("11:00 AM - 3:00 PM");
            d3.setPhone("9876543212");
            d3.setBio("Expert in women's health and maternity care.");
            doctorRepository.save(d3);

            Doctor d4 = new Doctor();
            d4.setName("Dr. Amit Desai");
            d4.setSpecialization("Cardiologist");
            d4.setClinicAddress("22 Koregaon Park, Pune");
            d4.setAvailableDays("Wed, Fri");
            d4.setAvailableTime("2:00 PM - 6:00 PM");
            d4.setPhone("9876543213");
            d4.setBio("Specialist in heart diseases with 20 years of experience.");
            doctorRepository.save(d4);

            System.out.println("✅ Sample doctors created!");
        }
    }
}
