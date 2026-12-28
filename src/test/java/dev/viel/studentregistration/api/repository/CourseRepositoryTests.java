package dev.viel.studentregistration.api.repository;

import dev.viel.studentregistration.entity.Course;
import dev.viel.studentregistration.repository.CourseRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
@AutoConfigureTestDatabase( connection = EmbeddedDatabaseConnection.H2)
public class CourseRepositoryTests {

    @Autowired
    private CourseRepository courseRepository;

    @Test
    public void findByName_shouldReturnCourseFiltered() {

        //Arrange
        Course course = Course.builder()
                .name("Computer Engineering")
                .durationInYears(3).build();
        Course course2 = Course.builder()
                .name("Architecture")
                .durationInYears(5).build();

        //Act
        courseRepository.save(course);
        courseRepository.save(course2);
        Course courseFiltered = courseRepository.findByName(course.getName());

        //Assert
        Assertions.assertThat(courseFiltered).isNotNull();
        Assertions.assertThat(courseFiltered.getName()).isEqualTo("Computer Engineering");
        Assertions.assertThat(courseFiltered.getDurationInYears()).isEqualTo(3);
    }

    @Test
    public void existsByName_shouldReturnTrue() {

        //Arrange
        Course course = Course.builder()
                .name("Computer Engineering")
                .durationInYears(3).build();
        Course course2 = Course.builder()
                .name("Architecture")
                .durationInYears(5).build();

        //Act
        courseRepository.save(course);
        courseRepository.save(course2);
        boolean courseExists = courseRepository.existsByName(course.getName());
        boolean courseExists2 = courseRepository.existsByName(course2.getName());

        //Assert
        Assertions.assertThat(courseExists).isTrue();
        Assertions.assertThat(courseExists2).isTrue();
    }

    @Test
    public void existsByName_shouldReturnFalse() {

        //Arrange
        Course course = Course.builder()
                .name("Computer Engineering")
                .durationInYears(3).build();

        //Act
        courseRepository.save(course);
        boolean courseExists = courseRepository.existsByName("Architecture");

        //Assert
        Assertions.assertThat(courseExists).isFalse();
    }

    @Test
    public void save_shouldThrowExceptionWhenNameAlreadyExists() {

        //Arrange
        Course course = Course.builder()
                .name("Computer Engineering")
                .durationInYears(3).build();
        Course course2 = Course.builder()
                .name("Computer Engineering")
                .durationInYears(3).build();

        //Act
        courseRepository.save(course);

        //Assert
        Assertions.assertThatThrownBy(() ->
                courseRepository.save(course2)
        ).isInstanceOf(DataIntegrityViolationException.class);
    }
}

