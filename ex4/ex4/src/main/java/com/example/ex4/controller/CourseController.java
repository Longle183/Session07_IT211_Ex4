package com.example.ex4.controller;

import com.example.ex4.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public String getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
}