package com.basic.course.app.controller;

import com.basic.course.app.bean.Course;
import com.basic.course.app.dto.RegistrationResponseDTO;
import com.basic.course.app.service.CourseService;
import com.basic.course.app.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:3000")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<Course> addCourse(@Valid @RequestBody Course course) {
        Course created = courseService.addCourse(course);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size) {

        if (page != null && size != null) {
            // Paginated response
            Pageable pageable = PageRequest.of(page, size, Sort.by("code"));
            Page<Course> coursePage = courseService.getAllCoursesPaginated(pageable);
            return ResponseEntity.ok(coursePage.getContent());
        } else {
            // All courses
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(courses);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        return ResponseEntity.ok(course);
    }

    @GetMapping("/{id}/registrations")
    public ResponseEntity<List<RegistrationResponseDTO>> getCourseRegistrations(@PathVariable Long id) {
        List<RegistrationResponseDTO> registrations = registrationService.getRegistrationsByCourseId(id);
        return ResponseEntity.ok(registrations);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody Course course) {
        Course updated = courseService.updateCourse(id, course);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}