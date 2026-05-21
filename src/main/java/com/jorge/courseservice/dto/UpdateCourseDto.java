package com.jorge.courseservice.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCourseDto(

        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Description is required")
        String description

) {
}