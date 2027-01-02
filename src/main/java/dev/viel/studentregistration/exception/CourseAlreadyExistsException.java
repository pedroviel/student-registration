package dev.viel.studentregistration.exception;

public class CourseAlreadyExistsException extends RuntimeException {
    public CourseAlreadyExistsException() {
        super("course already registered!");
    }
}
