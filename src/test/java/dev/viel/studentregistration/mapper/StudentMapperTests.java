package dev.viel.studentregistration.mapper;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class StudentMapperTests {

    @Test
    void toDto() {
    }

    @Test
    void toDtoList() {
    }

    @Test
    void toEntity_shouldThrowNullPointerException_whenDtoIsNull() {
        //Arrange
        var studentMapper = new StudentMapper();

        //Act

        //Assert
        Assertions
                .assertThatThrownBy(() -> studentMapper.toEntity(null))
                .isInstanceOf(NullPointerException.class).hasMessage("dto must not be null");
    }
}