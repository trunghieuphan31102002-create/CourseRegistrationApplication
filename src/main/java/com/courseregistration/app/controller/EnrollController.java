package com.courseregistration.app.controller;

import com.courseregistration.app.entity.Enrollment;
import com.courseregistration.app.service.EnrollmentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/enroll")
public class EnrollController {

    private final EnrollmentService enrollmentService;

    public EnrollController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public String myEnrollments(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<Enrollment> enrollments = enrollmentService.findByUsername(userDetails.getUsername());
        model.addAttribute("enrollments", enrollments);
        return "enroll/index";
    }

    @PostMapping("/{courseId}")
    public String enroll(@PathVariable Long courseId,
                         @AuthenticationPrincipal UserDetails userDetails,
                         Model model) {
        try {
            enrollmentService.enroll(userDetails.getUsername(), courseId);
            return "redirect:/enroll?success=true";
        } catch (IllegalStateException e) {
            return "redirect:/courses?alreadyEnrolled=true";
        } catch (Exception e) {
            return "redirect:/courses?error=true";
        }
    }
}
