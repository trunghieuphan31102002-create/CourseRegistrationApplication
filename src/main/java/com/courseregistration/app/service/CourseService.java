package com.courseregistration.app.service;

import com.courseregistration.app.entity.Category;
import com.courseregistration.app.entity.Course;
import com.courseregistration.app.repository.CategoryRepository;
import com.courseregistration.app.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private static final int PAGE_SIZE = 5;

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;

    public CourseService(CourseRepository courseRepository,
                         CategoryRepository categoryRepository) {
        this.courseRepository = courseRepository;
        this.categoryRepository = categoryRepository;
    }

    public Page<Course> findAllPaged(int page) {
        return courseRepository.findAll(PageRequest.of(page, PAGE_SIZE));
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    public Course save(Course course) {
        return courseRepository.save(course);
    }

    public Course create(String name, String image, Integer credits, String lecturer, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        Course course = new Course();
        course.setName(name);
        course.setImage(image);
        course.setCredits(credits);
        course.setLecturer(lecturer);
        course.setCategory(category);
        return courseRepository.save(course);
    }

    public Course update(Long id, String name, String image, Integer credits, String lecturer, Long categoryId) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        course.setName(name);
        course.setImage(image);
        course.setCredits(credits);
        course.setLecturer(lecturer);
        course.setCategory(category);
        return courseRepository.save(course);
    }

    public void deleteById(Long id) {
        courseRepository.deleteById(id);
    }

    public Page<Course> searchByName(String name, int page) {
        return courseRepository.findByNameContainingIgnoreCase(name, PageRequest.of(page, PAGE_SIZE));
    }

    public long countAll() {
        return courseRepository.count();
    }

    public List<Course> findFeatured() {
        return courseRepository.findTop6ByOrderByIdDesc();
    }
}
