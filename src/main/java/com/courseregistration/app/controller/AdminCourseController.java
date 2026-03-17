package com.courseregistration.app.controller;

import com.courseregistration.app.entity.Category;
import com.courseregistration.app.entity.Course;
import com.courseregistration.app.service.CategoryService;
import com.courseregistration.app.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {

    private final CourseService courseService;
    private final CategoryService categoryService;

    public AdminCourseController(CourseService courseService, CategoryService categoryService) {
        this.courseService = courseService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseService.findAll();
        model.addAttribute("courses", courses);
        return "admin/courses/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("isEdit", false);
        return "admin/courses/form";
    }

    @PostMapping("/create")
    public String createCourse(@RequestParam String name,
                               @RequestParam String image,
                               @RequestParam Integer credits,
                               @RequestParam String lecturer,
                               @RequestParam Long categoryId,
                               Model model) {
        try {
            courseService.create(name, image, credits, lecturer, categoryId);
            return "redirect:/admin/courses?success=created";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("isEdit", false);
            return "admin/courses/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        model.addAttribute("course", course);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("isEdit", true);
        return "admin/courses/form";
    }

    @PostMapping("/edit/{id}")
    public String updateCourse(@PathVariable Long id,
                               @RequestParam String name,
                               @RequestParam String image,
                               @RequestParam Integer credits,
                               @RequestParam String lecturer,
                               @RequestParam Long categoryId,
                               Model model) {
        try {
            courseService.update(id, name, image, credits, lecturer, categoryId);
            return "redirect:/admin/courses?success=updated";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("isEdit", true);
            Course course = courseService.findById(id).orElse(new Course());
            model.addAttribute("course", course);
            return "admin/courses/form";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteById(id);
        return "redirect:/admin/courses?success=deleted";
    }
}
