package dev.viel.studentregistration.service;

import dev.viel.studentregistration.entity.Student;
import dev.viel.studentregistration.exception.*;
import dev.viel.studentregistration.repository.StudentRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    @NonNull
    public Student createStudent(Student student) {

        String name = student.getName();
        String course = student.getCourse();

        Student registered = studentRepository.findByNameAndCourse(name, course);

        if(registered != null){
            throw new StudentAlreadyEnrolledException();
        }

        System.out.println(name + " successfully registered!");

        return studentRepository.save(student);
    }

    public void deleteStudent(UUID studentId) {

        if(!studentRepository.existsById(studentId)){
            throw new InvalidIdException();
        }

        String name = studentRepository.findById(studentId).get().getName();

        studentRepository.deleteById(studentId);
        System.out.println(name + " successfully deleted!");
    }

    public List<Student> findStudentsByCourse(String course) {

        if(!studentRepository.existsByCourse(course)){
            throw new InvalidMajorException();
        }

        List<Student> studentsInTheCourse = studentRepository.findByCourse(course);

        if(studentsInTheCourse.isEmpty()){
            throw new StudentNotFoundInCourseException();
        }

        return studentsInTheCourse;
    }

    public Student updateStudentCourse(UUID id, String course) {

        Student registeredStudent = findById(id);

        registeredStudent.setCourse(course);

        return studentRepository.save(registeredStudent);
    }

    public Student findById(UUID id) {

        return studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
    }
}
