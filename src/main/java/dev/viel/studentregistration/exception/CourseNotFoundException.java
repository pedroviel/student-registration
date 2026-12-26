package dev.viel.studentregistration.exception;

public class CourseNotFoundException extends RuntimeException{
    public CourseNotFoundException() {super("course not found!");}
}
