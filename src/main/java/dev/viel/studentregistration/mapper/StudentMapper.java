package dev.viel.studentregistration.mapper;

import dev.viel.studentregistration.controller.dto.StudentDto;
import dev.viel.studentregistration.entity.Student;
import lombok.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
public class StudentMapper {

    public StudentDto toDto(Student student) {

        return new StudentDto(student.getId(), student.getName(), student.getLastName(), student.getCourse());
    }

    public List<StudentDto> toDtoList(List<Student> students) {

        if(students == null) {
            return null;
        }

        return students.stream().map(this::toDto).toList();
    }

    public Student toEntity(StudentDto dto) {
        Objects.requireNonNull(dto, "dto must not be null");

        return new Student(dto.name(), dto.lastName(), dto.course());
    }
}
