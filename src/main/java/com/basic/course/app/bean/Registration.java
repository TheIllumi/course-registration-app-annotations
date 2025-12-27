package com.basic.course.app.bean;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    @JsonBackReference
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    @JsonBackReference
    private Course course;

    @NotBlank(message = "Semester is required")
    private String semester; // e.g., "Fall 2025"

    @Enumerated(EnumType.STRING)
    private RegistrationStatus status = RegistrationStatus.REGISTERED;

    private String grade; // e.g., "A", "B+", null for in-progress

    private LocalDateTime registrationDate = LocalDateTime.now();

    // Enum for registration status
    public enum RegistrationStatus {
        REGISTERED, DROPPED, COMPLETED
    }

    // Custom constructor for easy creation (without id and registrationDate)
    public Registration(Student student, Course course, String semester, RegistrationStatus status) {
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.status = status;
        this.registrationDate = LocalDateTime.now();
    }

    // Constructor with grade
    public Registration(Student student, Course course, String semester, RegistrationStatus status, String grade) {
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.status = status;
        this.grade = grade;
        this.registrationDate = LocalDateTime.now();
    }
}