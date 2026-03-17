package com.courseregistration.app.service;

import com.courseregistration.app.entity.Course;
import com.courseregistration.app.entity.Enrollment;
import com.courseregistration.app.entity.Student;
import com.courseregistration.app.repository.CourseRepository;
import com.courseregistration.app.repository.EnrollmentRepository;
import com.courseregistration.app.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enroll(String username, Long courseId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found: " + username));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        if (enrollmentRepository.existsByStudentStudentIdAndCourseId(student.getStudentId(), courseId)) {
            throw new IllegalStateException("Already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> findByUsername(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Student not found: " + username));
        return enrollmentRepository.findByStudent(student);
    }
}
