package com.basic.course.app.service;

import com.basic.course.app.bean.Course;
import com.basic.course.app.exception.CourseNotFoundException;
import com.basic.course.app.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Transactional
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Bonus: Pagination support
    public Page<Course> getAllCoursesPaginated(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
    }

    @Transactional
    public Course updateCourse(Long id, Course updatedCourse) {
        Course existing = getCourseById(id);
        existing.setCode(updatedCourse.getCode());
        existing.setTitle(updatedCourse.getTitle());
        existing.setCreditHours(updatedCourse.getCreditHours());
        existing.setMaxSeats(updatedCourse.getMaxSeats());
        existing.setPrerequisite(updatedCourse.getPrerequisite());
        return courseRepository.save(existing);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);
    }
}