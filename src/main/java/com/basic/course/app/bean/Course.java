package com.basic.course.app.bean;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "Course code is required")
    private String code; // e.g., "CSC-324"

    @NotBlank(message = "Course title is required")
    private String title;

    @Min(value = 1, message = "Credit hours must be at least 1")
    @Max(value = 6, message = "Credit hours cannot exceed 6")
    private int creditHours;

    @Min(value = 1, message = "Max seats must be at least 1")
    private int maxSeats;

    @ManyToOne(optional = true)
    @JoinColumn(name = "prerequisite_id")
    private Course prerequisite;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private Set<Registration> registrations = new HashSet<>();

    // Custom constructor for easy creation (without registrations and prerequisite)
    public Course(String code, String title, int creditHours, int maxSeats) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.maxSeats = maxSeats;
    }

    // Constructor with prerequisite
    public Course(String code, String title, int creditHours, int maxSeats, Course prerequisite) {
        this.code = code;
        this.title = title;
        this.creditHours = creditHours;
        this.maxSeats = maxSeats;
        this.prerequisite = prerequisite;
    }
}