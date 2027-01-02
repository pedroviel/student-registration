package dev.viel.studentregistration.mapper;

import dev.viel.studentregistration.controller.dto.CourseDto;
import dev.viel.studentregistration.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseDto toDto(Course course) {

        return new CourseDto(course.getId(), course.getName(), course.getDurationInYears());
    }

    public Course toEntity(CourseDto dto) {

        return new Course(dto.id(), dto.name(), dto.durationInYears());
    }
}
