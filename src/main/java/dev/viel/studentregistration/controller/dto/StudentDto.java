package dev.viel.studentregistration.controller.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;
public record StudentDto(

        UUID id,

        @NotBlank(message = "must not be blank")
        String name,

        @NotBlank(message = "must not be blank")
        String course
){}
