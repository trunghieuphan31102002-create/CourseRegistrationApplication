package com.courseregistration.app.repository;

import com.courseregistration.app.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Page<Course> findAll(Pageable pageable);

    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);

    List<Course> findTop6ByOrderByIdDesc();
}
