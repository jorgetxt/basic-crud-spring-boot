package com.jorge.courseservice.controller;

import com.jorge.courseservice.dto.CreateCourseDto;
import com.jorge.courseservice.dto.UpdateCourseDto;
import com.jorge.courseservice.entity.Course;
import com.jorge.courseservice.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getCourses() {
        return courseService.getCourses();
    }

    @PostMapping
    public Course createCourse(
            @Valid @RequestBody CreateCourseDto dto
    ) {
        return courseService.createCourse(dto);
    }

    @GetMapping("/{id}")
    public Course getCourseById(
            @PathVariable Long id
    ) {
        return courseService.getCourseById(id);
    }

    @PutMapping("/{id}")
    public Course updateCourse(

            @PathVariable Long id,

            @Valid
            @RequestBody
            UpdateCourseDto dto

    ) {

        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable Long id
    ) {

        courseService.deleteCourse(id);
    }
}