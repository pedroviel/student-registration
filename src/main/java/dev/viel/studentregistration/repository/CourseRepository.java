package dev.viel.studentregistration.repository;

import dev.viel.studentregistration.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Course findByName(String name);
    boolean existsByName(String name);
}
