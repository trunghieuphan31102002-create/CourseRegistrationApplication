package com.courseregistration.app.controller;

import com.courseregistration.app.entity.Course;
import com.courseregistration.app.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final CourseService courseService;

    public HomeController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String home(Model model) {
        long totalCourses = courseService.countAll();
        model.addAttribute("totalCourses", totalCourses);
        model.addAttribute("featuredCourses", courseService.findFeatured());
        return "home";
    }

    @GetMapping("/courses")
    public String courses(@RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "") String search,
                          Model model) {
        Page<Course> coursePage = search.isBlank()
                ? courseService.findAllPaged(page)
                : courseService.searchByName(search, page);
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("search", search);
        return "courses/list";
    }
}
