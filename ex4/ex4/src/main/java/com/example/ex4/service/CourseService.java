package com.example.ex4.service;

import com.example.ex4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseById(Long id) {
        if (id == 1) {
            return "Khóa học Java Spring Boot";
        }

        throw new ResourceNotFoundException("Không tìm thấy khóa học có id = " + id);
    }
}