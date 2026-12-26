package dev.viel.studentregistration.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record StudentDto(

        Long id,

        @NotBlank(message = "must not be blank")
        String name,

        @NotBlank(message = "must not be blank")
        String lastName,

        @NotBlank(message = "must not be blank")
        String course
){}
