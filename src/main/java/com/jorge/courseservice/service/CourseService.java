package com.jorge.courseservice.service;

import com.jorge.courseservice.dto.CreateCourseDto;
import com.jorge.courseservice.dto.UpdateCourseDto;
import com.jorge.courseservice.entity.Course;
import com.jorge.courseservice.repository.CourseRepository;
import com.jorge.courseservice.exception.CourseNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(
            CourseRepository courseRepository
    ) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    public Course createCourse(CreateCourseDto dto) {

        Course course = new Course();

        course.setTitle(dto.title());
        course.setDescription(dto.description());

        return courseRepository.save(course);
    }

    public Course getCourseById(Long id) {

        return courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(id)
                );
    }

    public Course updateCourse(
            Long id,
            UpdateCourseDto dto
    ) {

        Course course = courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(id)
                );

        course.setTitle(dto.title());
        course.setDescription(dto.description());

        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {

        Course course = courseRepository
                .findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(id)
                );

        courseRepository.delete(course);
    }

}