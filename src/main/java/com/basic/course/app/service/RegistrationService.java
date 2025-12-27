package com.basic.course.app.service;

import com.basic.course.app.bean.Course;
import com.basic.course.app.bean.Registration;
import com.basic.course.app.bean.Registration.RegistrationStatus;
import com.basic.course.app.bean.Student;
import com.basic.course.app.dto.RegistrationRequestDTO;
import com.basic.course.app.dto.RegistrationResponseDTO;
import com.basic.course.app.exception.*;
import com.basic.course.app.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    /**
     * Register a student for a course with business rule validation
     */
    @Transactional
    public RegistrationResponseDTO registerStudentToCourse(RegistrationRequestDTO request) {
        Student student = studentService.getStudentById(request.getStudentId());
        Course course = courseService.getCourseById(request.getCourseId());

        // Business Rule 1: Check if student already registered in this course for same semester
        List<Registration> existingRegistrations = registrationRepository
                .findByStudentIdAndCourseId(student.getId(), course.getId());

        boolean alreadyRegistered = existingRegistrations.stream()
                .anyMatch(r -> r.getSemester().equals(request.getSemester())
                        && r.getStatus() == RegistrationStatus.REGISTERED);

        if (alreadyRegistered) {
            throw new BusinessRuleViolationException(
                    "Student is already registered in this course for " + request.getSemester());
        }

        // Business Rule 2: Max 5 active courses per semester
        int activeCoursesCount = registrationRepository.countByStudentIdAndSemesterAndStatus(
                student.getId(), request.getSemester(), RegistrationStatus.REGISTERED);

        if (activeCoursesCount >= 5) {
            throw new BusinessRuleViolationException(
                    "Student cannot register for more than 5 courses in " + request.getSemester());
        }

        // Business Rule 3: Course capacity check
        int registeredStudents = registrationRepository
                .findByCourseIdAndSemesterAndStatus(
                        course.getId(), request.getSemester(), RegistrationStatus.REGISTERED)
                .size();

        if (registeredStudents >= course.getMaxSeats()) {
            throw new BusinessRuleViolationException(
                    "Course " + course.getCode() + " has reached maximum capacity");
        }

        // Business Rule 4: Prerequisite check
        if (course.getPrerequisite() != null) {
            Course prerequisite = course.getPrerequisite();
            List<Registration> prereqRegistrations = registrationRepository
                    .findByStudentIdAndCourseId(student.getId(), prerequisite.getId());

            boolean hasCompletedPrerequisite = prereqRegistrations.stream()
                    .anyMatch(r -> r.getStatus() == RegistrationStatus.COMPLETED);

            if (!hasCompletedPrerequisite) {
                throw new BusinessRuleViolationException(
                        "Student must complete prerequisite course: " +
                                prerequisite.getCode() + " - " + prerequisite.getTitle());
            }
        }

        // All validations passed - create registration
        Registration registration = new Registration();
        registration.setStudent(student);
        registration.setCourse(course);
        registration.setSemester(request.getSemester());
        registration.setStatus(RegistrationStatus.REGISTERED);

        Registration saved = registrationRepository.save(registration);
        return mapToResponseDTO(saved);
    }

    public List<RegistrationResponseDTO> getAllRegistrations() {
        return registrationRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public RegistrationResponseDTO getRegistrationById(Long id) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new RegistrationNotFoundException(id));
        return mapToResponseDTO(registration);
    }

    public List<RegistrationResponseDTO> getRegistrationsByStudentId(Long studentId) {
        // Verify student exists
        studentService.getStudentById(studentId);
        return registrationRepository.findByStudentId(studentId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<RegistrationResponseDTO> getRegistrationsByCourseId(Long courseId) {
        // Verify course exists
        courseService.getCourseById(courseId);
        return registrationRepository.findByCourseId(courseId).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public RegistrationResponseDTO updateRegistrationStatus(Long id, String status, String grade) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new RegistrationNotFoundException(id));

        try {
            registration.setStatus(RegistrationStatus.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BusinessRuleViolationException("Invalid status: " + status);
        }

        if (grade != null && !grade.trim().isEmpty()) {
            registration.setGrade(grade);
        }

        Registration updated = registrationRepository.save(registration);
        return mapToResponseDTO(updated);
    }

    @Transactional
    public void deleteRegistration(Long id) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new RegistrationNotFoundException(id));
        registrationRepository.delete(registration);
    }

    /**
     * Helper method to convert Registration entity to DTO
     */
    private RegistrationResponseDTO mapToResponseDTO(Registration registration) {
        RegistrationResponseDTO dto = new RegistrationResponseDTO();
        dto.setId(registration.getId());
        dto.setStudentId(registration.getStudent().getId());
        dto.setStudentName(registration.getStudent().getName());
        dto.setStudentRollNo(registration.getStudent().getRollNo());
        dto.setCourseId(registration.getCourse().getId());
        dto.setCourseCode(registration.getCourse().getCode());
        dto.setCourseTitle(registration.getCourse().getTitle());
        dto.setSemester(registration.getSemester());
        dto.setStatus(registration.getStatus().name());
        dto.setGrade(registration.getGrade());
        dto.setRegistrationDate(registration.getRegistrationDate());
        return dto;
    }
}