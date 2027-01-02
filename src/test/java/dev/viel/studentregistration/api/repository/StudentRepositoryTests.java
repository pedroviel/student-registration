package dev.viel.studentregistration.api.repository;

import dev.viel.studentregistration.entity.Student;
import dev.viel.studentregistration.repository.StudentRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;
import java.util.Optional;

@DataJpaTest
@AutoConfigureTestDatabase(connection = EmbeddedDatabaseConnection.H2)
public class StudentRepositoryTests {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    public void existsByNameAndLastNameAndCourse_shouldReturnTrue() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();
        Student student2 = Student.builder()
                .name("Pedro")
                .lastName("Silva")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        studentRepository.save(student2);
        boolean isEnrolled = studentRepository.existsByNameAndLastNameAndCourse(student.getName(), student.getLastName(), student.getCourse());
        boolean isEnrolled2 = studentRepository.existsByNameAndLastNameAndCourse(student2.getName(), student2.getLastName(), student2.getCourse());

        //Assert
        Assertions.assertThat(isEnrolled).isTrue();
        Assertions.assertThat(isEnrolled2).isTrue();
    }

    @Test
    public void existsByNameAndLastNameAndCourse_shouldReturnFalse() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        boolean isEnrolled = studentRepository.existsByNameAndLastNameAndCourse(student.getName(), "Silva", student.getCourse());

        //Assert
        Assertions.assertThat(isEnrolled).isFalse();
    }

    @Test
    public void findById_shouldReturnStudentFiltered() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        Optional<Student> studentFiltered = studentRepository.findById(student.getId());

        //Assert
        Assertions.assertThat(studentFiltered).isPresent();
        Assertions.assertThat(studentFiltered.get().getName()).isEqualTo("Pedro");
        Assertions.assertThat(studentFiltered.get().getLastName()).isEqualTo("Viel");
        Assertions.assertThat(studentFiltered.get().getCourse()).isEqualTo("Computer Engineering");
    }

    @Test
    public void findByCourse_shouldReturnOnlyStudentsFiltered() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();
        Student student2 = Student.builder()
                .name("Pedro")
                .lastName("Cezar")
                .course("Administration").build();
        Student student3 = Student.builder()
                .name("Obiwan")
                .lastName("Kenobi")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        studentRepository.save(student2);
        studentRepository.save(student3);
        List<Student> studentsOnCourse = studentRepository.findByCourse(student.getCourse());

        //Assert
        Assertions.assertThat(studentsOnCourse)
                .extracting(Student::getLastName)
                .containsExactlyInAnyOrder("Viel", "Kenobi");
    }

    @Test
    public void existsByCourse_shouldReturnTrue() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        boolean courseExists = studentRepository.existsByCourse(student.getCourse());

        //Assert
        Assertions.assertThat(courseExists).isTrue();
    }

    @Test
    public void existsByCourse_shouldReturnFalse() {

        //Arrange
        Student student = Student.builder()
                .name("Pedro")
                .lastName("Viel")
                .course("Computer Engineering").build();

        //Act
        studentRepository.save(student);
        boolean courseExists = studentRepository.existsByCourse("Administration");

        //Assert
        Assertions.assertThat(courseExists).isFalse();
    }
}
