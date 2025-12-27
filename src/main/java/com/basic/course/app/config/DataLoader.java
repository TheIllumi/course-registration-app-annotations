package com.basic.course.app.config;

import com.basic.course.app.bean.Course;
import com.basic.course.app.bean.Registration;
import com.basic.course.app.bean.Registration.RegistrationStatus;
import com.basic.course.app.bean.Student;
import com.basic.course.app.repository.CourseRepository;
import com.basic.course.app.repository.RegistrationRepository;
import com.basic.course.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Override
    public void run(String... args) throws Exception {

        // Prevent duplicate seeding
        if (studentRepository.count() > 0 || courseRepository.count() > 0 || registrationRepository.count() > 0) {
            System.out.println("Data already exists. Skipping initial seed.");
            return;
        }

        System.out.println("Loading initial seed data...");

        // ============================
        // Students
        // ============================
        Student s1 = new Student("2021-CS-001", "Ahmed Ali", "ahmed.ali@example.com", "BSCS", 5);
        Student s2 = new Student("2021-CS-002", "Fatima Khan", "fatima.khan@example.com", "BSCS", 5);
        Student s3 = new Student("2021-SE-001", "Hassan Raza", "hassan.raza@example.com", "BSE", 6);
        Student s4 = new Student("2022-CS-015", "Ayesha Malik", "ayesha.malik@example.com", "BSCS", 3);
        Student s5 = new Student("2022-SE-008", "Ali Ahmed", "ali.ahmed@example.com", "BSE", 4);

        s1 = studentRepository.save(s1);
        s2 = studentRepository.save(s2);
        s3 = studentRepository.save(s3);
        s4 = studentRepository.save(s4);
        s5 = studentRepository.save(s5);

        System.out.println("Created 5 students.");

        // ============================
        // Courses
        // ============================
        Course c1 = new Course("CSC-101", "Programming Fundamentals", 3, 40);
        c1 = courseRepository.save(c1);

        Course c2 = new Course("CSC-201", "Object Oriented Programming", 4, 35, c1);
        c2 = courseRepository.save(c2);

        Course c3 = new Course("CSC-324", "Web Engineering", 3, 30, c2);
        c3 = courseRepository.save(c3);

        Course c4 = new Course("CSC-401", "Database Systems", 4, 30);
        c4 = courseRepository.save(c4);

        Course c5 = new Course("CSC-501", "Software Engineering", 3, 25);
        c5 = courseRepository.save(c5);

        System.out.println("Created 5 courses with prerequisite chain: CSC-101 → CSC-201 → CSC-324.");

        // ============================
        // Registrations
        // ============================

        // Ahmed (completed prerequisites and registered)
        Registration r1 = new Registration(s1, c1, "Spring 2024", RegistrationStatus.COMPLETED, "A");
        Registration r2 = new Registration(s1, c2, "Fall 2024", RegistrationStatus.COMPLETED, "B+");
        Registration r3 = new Registration(s1, c3, "Fall 2025", RegistrationStatus.REGISTERED);
        Registration r4 = new Registration(s1, c4, "Fall 2025", RegistrationStatus.REGISTERED);

        // Fatima (similar path)
        Registration r5 = new Registration(s2, c1, "Spring 2024", RegistrationStatus.COMPLETED, "A-");
        Registration r6 = new Registration(s2, c2, "Fall 2024", RegistrationStatus.COMPLETED, "A");
        Registration r7 = new Registration(s2, c3, "Fall 2025", RegistrationStatus.REGISTERED);

        // Hassan (different program, different courses)
        Registration r8 = new Registration(s3, c4, "Fall 2025", RegistrationStatus.REGISTERED);
        Registration r9 = new Registration(s3, c5, "Fall 2025", RegistrationStatus.REGISTERED);

        // Ayesha (recent completion)
        Registration r10 = new Registration(s4, c1, "Spring 2025", RegistrationStatus.COMPLETED, "A");
        Registration r11 = new Registration(s4, c2, "Fall 2025", RegistrationStatus.REGISTERED);

        // Ali (only completed CSC-101)
        Registration r12 = new Registration(s5, c1, "Summer 2025", RegistrationStatus.COMPLETED, "B");

        registrationRepository.save(r1);
        registrationRepository.save(r2);
        registrationRepository.save(r3);
        registrationRepository.save(r4);
        registrationRepository.save(r5);
        registrationRepository.save(r6);
        registrationRepository.save(r7);
        registrationRepository.save(r8);
        registrationRepository.save(r9);
        registrationRepository.save(r10);
        registrationRepository.save(r11);
        registrationRepository.save(r12);

        System.out.println("Created 12 sample registrations.");

        // ============================
        // Summary
        // ============================
        System.out.println("------------------------------------------------------------");
        System.out.println("Seed Data Loaded Successfully");
        System.out.println("------------------------------------------------------------");
        System.out.println("Students: " + studentRepository.count());
        System.out.println("Courses: " + courseRepository.count());
        System.out.println("Registrations: " + registrationRepository.count());
        System.out.println();
        System.out.println("API Base URL: http://localhost:8080/api");
        System.out.println(" - Students:       http://localhost:8080/api/students");
        System.out.println(" - Courses:        http://localhost:8080/api/courses");
        System.out.println(" - Registrations:  http://localhost:8080/api/registrations");
        System.out.println("------------------------------------------------------------");
    }
}