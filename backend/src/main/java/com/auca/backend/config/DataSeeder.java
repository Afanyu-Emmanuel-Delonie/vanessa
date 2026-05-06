package com.auca.backend.config;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.auca.backend.model.Admin;
import com.auca.backend.model.Appointment;
import com.auca.backend.model.AppointmentStatus;
import com.auca.backend.model.Doctor;
import com.auca.backend.model.DoctorAvailability;
import com.auca.backend.model.MedicalRecord;
import com.auca.backend.model.Notification;
import com.auca.backend.model.Patient;
import com.auca.backend.model.Role;
import com.auca.backend.repository.AdminRepo;
import com.auca.backend.repository.AppointmentRepo;
import com.auca.backend.repository.AvailabilityRepo;
import com.auca.backend.repository.DoctorRepo;
import com.auca.backend.repository.MedicalRecordRepo;
import com.auca.backend.repository.NotificationRepo;
import com.auca.backend.repository.PatientRepo;
import com.auca.backend.repository.UserRepo;

@Component
@Profile("seed")
public class DataSeeder implements ApplicationRunner {
    private final NotificationRepo notificationRepo;
    private final MedicalRecordRepo medicalRecordRepo;
    private final AppointmentRepo appointmentRepo;
    private final AvailabilityRepo availabilityRepo;
    private final AdminRepo adminRepo;
    private final DoctorRepo doctorRepo;
    private final PatientRepo patientRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(NotificationRepo notificationRepo,
            MedicalRecordRepo medicalRecordRepo,
            AppointmentRepo appointmentRepo,
            AvailabilityRepo availabilityRepo,
            AdminRepo adminRepo,
            DoctorRepo doctorRepo,
            PatientRepo patientRepo,
            UserRepo userRepo,
            PasswordEncoder passwordEncoder) {
        this.notificationRepo = notificationRepo;
        this.medicalRecordRepo = medicalRecordRepo;
        this.appointmentRepo = appointmentRepo;
        this.availabilityRepo = availabilityRepo;
        this.adminRepo = adminRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedData();
    }

    private void seedData() {
        notificationRepo.deleteAllInBatch();
        medicalRecordRepo.deleteAllInBatch();
        appointmentRepo.deleteAllInBatch();
        availabilityRepo.deleteAllInBatch();
        adminRepo.deleteAllInBatch();
        doctorRepo.deleteAllInBatch();
        patientRepo.deleteAllInBatch();
        userRepo.deleteAllInBatch();

        // ── Users ─────────────────────────────────────────────────────────────
        Admin admin = new Admin();
        admin.setFullname("System Admin");
        admin.setEmail("admin@dhams.com");
        admin.setPassword(passwordEncoder.encode("Admin@123"));
        admin.setPhone("+250700000001");
        admin.setRole(Role.ADMIN);
        admin.setPermission("ALL");

        Doctor doctor1 = new Doctor();
        doctor1.setFullname("Dr. Sarah Mutesi");
        doctor1.setEmail("sarah.mutesi@dhams.com");
        doctor1.setPassword(passwordEncoder.encode("Doctor@123"));
        doctor1.setPhone("+250700000002");
        doctor1.setRole(Role.DOCTOR);
        doctor1.setSpecialization("Cardiology");
        doctor1.setQualification("MD");

        Doctor doctor2 = new Doctor();
        doctor2.setFullname("Dr. James Mugisha");
        doctor2.setEmail("james.mugisha@dhams.com");
        doctor2.setPassword(passwordEncoder.encode("Doctor@123"));
        doctor2.setPhone("+250700000003");
        doctor2.setRole(Role.DOCTOR);
        doctor2.setSpecialization("General Practice");
        doctor2.setQualification("MBBS");

        Doctor doctor3 = new Doctor();
        doctor3.setFullname("Dr. Aline Umutoni");
        doctor3.setEmail("aline.umutoni@dhams.com");
        doctor3.setPassword(passwordEncoder.encode("Doctor@123"));
        doctor3.setPhone("+250700000004");
        doctor3.setRole(Role.DOCTOR);
        doctor3.setSpecialization("Pediatrics");
        doctor3.setQualification("MD, Pediatrics");

        Doctor doctor4 = new Doctor();
        doctor4.setFullname("Dr. Patrick Niyonsenga");
        doctor4.setEmail("patrick.niyonsenga@dhams.com");
        doctor4.setPassword(passwordEncoder.encode("Doctor@123"));
        doctor4.setPhone("+250700000005");
        doctor4.setRole(Role.DOCTOR);
        doctor4.setSpecialization("Dermatology");
        doctor4.setQualification("MBChB");

        Patient patient1 = new Patient();
        patient1.setFullname("Vanessa Uwimana");
        patient1.setEmail("vanessa.uwimana@dhams.com");
        patient1.setPassword(passwordEncoder.encode("Patient@123"));
        patient1.setPhone("+250788123456");
        patient1.setRole(Role.PATIENT);
        patient1.setGender("Female");
        patient1.setAddress("Kigali, Rwanda");
        patient1.setDateOfBirth(java.sql.Date.valueOf(LocalDate.of(1998, 4, 15)));
        patient1.setBloodGroup("O+");

        Patient patient2 = new Patient();
        patient2.setFullname("John Doe");
        patient2.setEmail("john.doe@dhams.com");
        patient2.setPassword(passwordEncoder.encode("Patient@123"));
        patient2.setPhone("+250788654321");
        patient2.setRole(Role.PATIENT);
        patient2.setGender("Male");
        patient2.setAddress("Kigali, Rwanda");
        patient2.setDateOfBirth(java.sql.Date.valueOf(LocalDate.of(2000, 1, 15)));
        patient2.setBloodGroup("A+");

        Patient patient3 = new Patient();
        patient3.setFullname("Aimee Mukamana");
        patient3.setEmail("aimee.mukamana@dhams.com");
        patient3.setPassword(passwordEncoder.encode("Patient@123"));
        patient3.setPhone("+250788111222");
        patient3.setRole(Role.PATIENT);
        patient3.setGender("Female");
        patient3.setAddress("Gasabo, Kigali");
        patient3.setDateOfBirth(java.sql.Date.valueOf(LocalDate.of(2003, 8, 22)));
        patient3.setBloodGroup("B+");

        Patient patient4 = new Patient();
        patient4.setFullname("Eric Habimana");
        patient4.setEmail("eric.habimana@dhams.com");
        patient4.setPassword(passwordEncoder.encode("Patient@123"));
        patient4.setPhone("+250788333444");
        patient4.setRole(Role.PATIENT);
        patient4.setGender("Male");
        patient4.setAddress("Nyarugenge, Kigali");
        patient4.setDateOfBirth(java.sql.Date.valueOf(LocalDate.of(1996, 11, 3)));
        patient4.setBloodGroup("O-");

        adminRepo.save(admin);
        List<Doctor> doctors = doctorRepo.saveAll(List.of(doctor1, doctor2, doctor3, doctor4));
        List<Patient> patients = patientRepo.saveAll(List.of(patient1, patient2, patient3, patient4));

        // ── Availability slots ────────────────────────────────────────────────
        // Sarah — past booked slots (for completed appointments)
        DoctorAvailability ss1 = slot(doctors.get(0), LocalDate.now().minusDays(60), 9, 0, 10, 0, false);
        DoctorAvailability ss2 = slot(doctors.get(0), LocalDate.now().minusDays(45), 10, 0, 11, 0, false);
        DoctorAvailability ss3 = slot(doctors.get(0), LocalDate.now().minusDays(30), 9, 0, 10, 0, false);
        DoctorAvailability ss4 = slot(doctors.get(0), LocalDate.now().minusDays(14), 14, 0, 15, 0, false);
        DoctorAvailability ss5 = slot(doctors.get(0), LocalDate.now().minusDays(7),  9, 0, 10, 0, false);
        DoctorAvailability ss6 = slot(doctors.get(0), LocalDate.now().minusDays(3),  10, 0, 11, 0, false);
        // Sarah — upcoming open slots
        DoctorAvailability ss7  = slot(doctors.get(0), LocalDate.now().plusDays(1),  9, 0, 10, 0, true);
        DoctorAvailability ss8  = slot(doctors.get(0), LocalDate.now().plusDays(1),  10, 0, 11, 0, true);
        DoctorAvailability ss9  = slot(doctors.get(0), LocalDate.now().plusDays(2),  9, 0, 10, 0, false);
        DoctorAvailability ss10 = slot(doctors.get(0), LocalDate.now().plusDays(3),  14, 0, 15, 0, true);
        DoctorAvailability ss11 = slot(doctors.get(0), LocalDate.now().plusDays(5),  9, 0, 10, 0, true);
        // Other doctors
        DoctorAvailability d2s1 = slot(doctors.get(1), LocalDate.now().minusDays(20), 10, 0, 11, 0, false);
        DoctorAvailability d2s2 = slot(doctors.get(1), LocalDate.now().plusDays(2),   10, 0, 11, 0, true);
        DoctorAvailability d3s1 = slot(doctors.get(2), LocalDate.now().minusDays(10), 14, 0, 15, 0, false);
        DoctorAvailability d3s2 = slot(doctors.get(2), LocalDate.now().plusDays(1),   14, 0, 15, 0, false);
        DoctorAvailability d4s1 = slot(doctors.get(3), LocalDate.now().minusDays(5),  8, 30, 9, 30, false);
        DoctorAvailability d4s2 = slot(doctors.get(3), LocalDate.now().plusDays(3),   8, 30, 9, 30, true);

        List<DoctorAvailability> slots = availabilityRepo.saveAll(List.of(
                ss1, ss2, ss3, ss4, ss5, ss6, ss7, ss8, ss9, ss10, ss11,
                d2s1, d2s2, d3s1, d3s2, d4s1, d4s2));
        // indices:  0    1    2    3    4    5    6    7    8    9    10
        //          11   12   13   14   15   16

        // ── Appointments ──────────────────────────────────────────────────────
        // Vanessa — 4 past completed with Sarah
        Appointment a1 = appt(patients.get(0), doctors.get(0), slots.get(0), "Chest pain and shortness of breath", AppointmentStatus.COMPLETED);
        Appointment a2 = appt(patients.get(0), doctors.get(0), slots.get(1), "Follow-up after ECG results", AppointmentStatus.COMPLETED);
        Appointment a3 = appt(patients.get(0), doctors.get(0), slots.get(2), "Blood pressure monitoring", AppointmentStatus.COMPLETED);
        Appointment a4 = appt(patients.get(0), doctors.get(0), slots.get(3), "Medication review — Amlodipine dosage", AppointmentStatus.COMPLETED);
        // Vanessa — 1 past cancelled
        Appointment a5 = appt(patients.get(0), doctors.get(0), slots.get(4), "Routine check-up", AppointmentStatus.CANCELLED);
        // Vanessa — 1 past completed with James
        Appointment a6 = appt(patients.get(0), doctors.get(1), slots.get(11), "General wellness and lab review", AppointmentStatus.COMPLETED);
        // Vanessa — upcoming confirmed with Sarah
        Appointment a7 = appt(patients.get(0), doctors.get(0), slots.get(8), "Quarterly cardiac review", AppointmentStatus.CONFIRMED);
        // Vanessa — upcoming pending with Aline
        Appointment a8 = appt(patients.get(0), doctors.get(2), slots.get(14), "General wellness check", AppointmentStatus.PENDING);

        // Other patients with Sarah — gives her a full schedule
        Appointment a9  = appt(patients.get(1), doctors.get(0), slots.get(5),  "Palpitations and fatigue", AppointmentStatus.COMPLETED);
        Appointment a10 = appt(patients.get(2), doctors.get(0), slots.get(6),  "Chest tightness evaluation", AppointmentStatus.CONFIRMED);
        Appointment a11 = appt(patients.get(3), doctors.get(0), slots.get(9),  "Post-surgery cardiac follow-up", AppointmentStatus.PENDING);

        // Other doctors' appointments
        Appointment a12 = appt(patients.get(1), doctors.get(1), slots.get(12), "Flu symptoms and fatigue", AppointmentStatus.COMPLETED);
        Appointment a13 = appt(patients.get(2), doctors.get(2), slots.get(13), "Child wellness check", AppointmentStatus.COMPLETED);
        Appointment a14 = appt(patients.get(3), doctors.get(3), slots.get(15), "Skin rash evaluation", AppointmentStatus.CANCELLED);

        List<Appointment> appointments = appointmentRepo.saveAll(List.of(
                a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14));
        // indices: 0   1   2   3   4   5   6   7   8   9   10  11  12  13

        // ── Medical Records ───────────────────────────────────────────────────
        // Vanessa — 4 records written by Sarah
        MedicalRecord r1 = record(patients.get(0), appointments.get(0),
                "Hypertension Stage 1",
                "Amlodipine 5mg once daily",
                "Monitor BP weekly. Reduce salt intake and avoid caffeine.",
                LocalDate.now().minusDays(60));

        MedicalRecord r2 = record(patients.get(0), appointments.get(1),
                "Hypertension — stable, ECG normal sinus rhythm",
                "Continue Amlodipine 5mg. Add Losartan 50mg if BP exceeds 140.",
                "ECG shows normal sinus rhythm. Patient responding well to treatment.",
                LocalDate.now().minusDays(45));

        MedicalRecord r3 = record(patients.get(0), appointments.get(2),
                "Controlled hypertension — BP improving",
                "Amlodipine 5mg + Losartan 50mg once daily",
                "BP 128/82 — good progress. Continue current regimen for 4 weeks.",
                LocalDate.now().minusDays(30));

        MedicalRecord r4 = record(patients.get(0), appointments.get(3),
                "Mild tachycardia observed",
                "Metoprolol 25mg once daily added to existing regimen",
                "Resting HR 102 bpm. Advised to reduce stress and increase rest. Follow up in 2 weeks.",
                LocalDate.now().minusDays(14));

        // Vanessa — 1 record from James visit
        MedicalRecord r5 = record(patients.get(0), appointments.get(5),
                "Seasonal allergies and mild anaemia",
                "Cetirizine 10mg once daily. Ferrous sulphate 200mg twice daily.",
                "Haemoglobin 10.2 g/dL. Increase iron-rich foods. Review in 6 weeks.",
                LocalDate.now().minusDays(20));

        // Other patients — records written by Sarah
        MedicalRecord r6 = record(patients.get(1), appointments.get(8),
                "Paroxysmal atrial fibrillation",
                "Flecainide 100mg twice daily",
                "Holter monitor recommended. Avoid stimulants and alcohol.",
                LocalDate.now().minusDays(3));

        MedicalRecord r7 = record(patients.get(1), appointments.get(11),
                "Upper respiratory tract infection",
                "Amoxicillin 500mg three times daily for 5 days. Paracetamol 500mg as needed.",
                "Throat swab taken. Avoid cold drinks. Rest for 3 days.",
                LocalDate.now().minusDays(20));

        MedicalRecord r8 = record(patients.get(2), appointments.get(12),
                "Routine pediatric wellness visit",
                "Vitamin D 400 IU daily",
                "Growth on track. All immunisations up to date. Schedule follow-up in 3 months.",
                LocalDate.now().minusDays(10));

        medicalRecordRepo.saveAll(List.of(r1, r2, r3, r4, r5, r6, r7, r8));

        // ── Notifications ─────────────────────────────────────────────────────
        Notification n1 = notif(appointments.get(6),
                "Your appointment with Dr. Sarah Mutesi has been confirmed.",
                "APPOINTMENT_CONFIRMATION", LocalDateTime.now().minusHours(2), false);
        Notification n2 = notif(appointments.get(0),
                "Your medical record from your last visit is now available.",
                "MEDICAL_RECORD_UPDATE", LocalDateTime.now().minusDays(60), true);
        Notification n3 = notif(appointments.get(3),
                "New medical record added by Dr. Sarah Mutesi.",
                "MEDICAL_RECORD_UPDATE", LocalDateTime.now().minusDays(14), false);
        Notification n4 = notif(appointments.get(4),
                "Your appointment has been cancelled. Please reschedule.",
                "APPOINTMENT_CANCELLED", LocalDateTime.now().minusDays(7), true);
        Notification n5 = notif(appointments.get(7),
                "Your appointment request is pending confirmation.",
                "APPOINTMENT_PENDING", LocalDateTime.now().minusHours(5), false);

        notificationRepo.saveAll(List.of(n1, n2, n3, n4, n5));
    }

    private DoctorAvailability slot(Doctor doctor, LocalDate date, int sh, int sm, int eh, int em, boolean available) {
        DoctorAvailability s = new DoctorAvailability();
        s.setDoctor(doctor);
        s.setDate(date);
        s.setStartTime(LocalTime.of(sh, sm));
        s.setEndTime(LocalTime.of(eh, em));
        s.setAvailable(available);
        return s;
    }

    private Appointment appt(Patient patient, Doctor doctor, DoctorAvailability slot, String note, AppointmentStatus status) {
        Appointment a = new Appointment();
        a.setPatient(patient);
        a.setDoctor(doctor);
        a.setAvailabilitySlot(slot);
        a.setDate(slot.getDate());
        a.setTime(slot.getStartTime());
        a.setNote(note);
        a.setStatus(status);
        return a;
    }

    private MedicalRecord record(Patient patient, Appointment appointment, String diagnosis, String prescription, String note, LocalDate visitDate) {
        MedicalRecord r = new MedicalRecord();
        r.setPatient(patient);
        r.setAppointment(appointment);
        r.setDiagnosis(diagnosis);
        r.setPrescription(prescription);
        r.setNote(note);
        r.setVisitDate(visitDate);
        return r;
    }

    private Notification notif(Appointment appointment, String message, String type, LocalDateTime sentAt, boolean read) {
        Notification n = new Notification();
        n.setAppointment(appointment);
        n.setMessage(message);
        n.setType(type);
        n.setSentAt(sentAt);
        n.setRead(read);
        return n;
    }
}
