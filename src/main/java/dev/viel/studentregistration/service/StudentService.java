package dev.viel.studentregistration.service;

import dev.viel.studentregistration.entity.Student;
import dev.viel.studentregistration.exception.*;
import dev.viel.studentregistration.repository.StudentRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(@NonNull Student student) {

        String name = student.getName();
        String lastName = student.getLastName();
        String course = student.getCourse();

        if (studentRepository.existsByNameAndLastNameAndCourse(name, lastName, course)) {
            throw new StudentAlreadyEnrolledException();
        }

        Student registered = studentRepository.save(student);

        log.info("student registered with id {}", registered.getId());

        return registered;
    }

    public void deleteStudent(Long studentId) {

        if(!studentRepository.existsById(studentId)){
            throw new IdNotFoundException();
        }

        Student student = studentRepository.findById(studentId).get();
        String name = student.getName();
        String lastName = student.getLastName();

        studentRepository.deleteById(studentId);

        log.info("{}{} successfully deleted!", name, lastName);
    }

    public List<Student> findStudentsByCourse(String course) {

        if(!studentRepository.existsByCourse(course)){
            throw new CourseNotFoundException();
        }

        List<Student> studentsInTheCourse = studentRepository.findByCourse(course);

        if(studentsInTheCourse.isEmpty()){
            throw new StudentNotFoundInCourseException();
        }

        return studentsInTheCourse;
    }

    public Student updateStudentCourse(Long id, String course) {

        Student registeredStudent = findById(id);

        registeredStudent.setCourse(course);

        return studentRepository.save(registeredStudent);
    }

    public Student findById(Long id) {

        return studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
    }
}
