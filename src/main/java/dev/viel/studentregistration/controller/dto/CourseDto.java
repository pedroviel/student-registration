package dev.viel.studentregistration.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CourseDto(
        Long id,

        @NotBlank(message = "must not be blank")
        String name,

        @NotNull(message = "must not be null")
        @Positive(message = "the value must be greater than zero")
        Integer durationInYears
) {}
