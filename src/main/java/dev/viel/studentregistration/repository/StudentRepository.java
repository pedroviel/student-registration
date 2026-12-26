package dev.viel.studentregistration.repository;

import dev.viel.studentregistration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Student findByName(String name);
    List<Student> findByCourse(String course);
    boolean existsByNameAndLastNameAndCourse(String name, String lastName, String course);
    boolean existsByCourse(String course);
}
