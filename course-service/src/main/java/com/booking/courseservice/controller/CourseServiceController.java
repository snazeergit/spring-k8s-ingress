package com.booking.courseservice.controller;

import com.booking.courseservice.dto.Course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/v1/course")
public class CourseServiceController {

    @GetMapping("/allCourses")
    public List<Course> viewCourses() {
        return Stream.of(
                new Course("C001", "Java Basics", 199.99),
                new Course("C002", "Spring Boot Mastery", 299.99),
                new Course("C003", "Angular for Beginners", 249.99),
                new Course("C004", "Microservices Architecture", 399.99),
                new Course("C005", "Kubernetes for Developers", 349.99)
        ).collect(Collectors.toList());
    }

}
