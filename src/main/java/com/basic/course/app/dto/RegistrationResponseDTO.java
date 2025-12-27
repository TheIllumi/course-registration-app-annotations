package com.basic.course.app.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationResponseDTO {

    private Long id;
    private Long studentId;
    private String studentName;
    private String studentRollNo;
    private Long courseId;
    private String courseCode;
    private String courseTitle;
    private String semester;
    private String status;
    private String grade;
    private LocalDateTime registrationDate;
}