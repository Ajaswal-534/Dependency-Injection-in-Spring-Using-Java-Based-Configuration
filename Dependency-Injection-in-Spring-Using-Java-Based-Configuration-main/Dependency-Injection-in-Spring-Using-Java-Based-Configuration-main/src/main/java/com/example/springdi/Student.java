package com.example.springdi;

public class Student {

    // The Student class has a dependency on the Course class
    private Course course;

    // The dependency is injected through the constructor
    public Student(Course course) {
        this.course = course;
    }

    public void displayCourseInfo() {
        System.out.println("I am studying: " + course.getSubject());
    }
}