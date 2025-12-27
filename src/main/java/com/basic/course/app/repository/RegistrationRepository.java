package com.basic.course.app.repository;

import com.basic.course.app.bean.Registration;
import com.basic.course.app.bean.Registration.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByStudentId(Long studentId);
    List<Registration> findByCourseId(Long courseId);
    List<Registration> findBySemester(String semester);
    List<Registration> findByStudentIdAndSemester(Long studentId, String semester);
    List<Registration> findByStudentIdAndCourseId(Long studentId, Long courseId);
    List<Registration> findByCourseIdAndSemesterAndStatus(Long courseId, String semester, RegistrationStatus status);
    int countByStudentIdAndSemesterAndStatus(Long studentId, String semester, RegistrationStatus status);
}