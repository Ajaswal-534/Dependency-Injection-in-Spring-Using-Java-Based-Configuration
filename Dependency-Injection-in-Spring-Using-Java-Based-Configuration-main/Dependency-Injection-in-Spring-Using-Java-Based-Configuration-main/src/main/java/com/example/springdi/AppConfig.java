package com.example.springdi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 1. Mark this class as a configuration file
@Configuration
public class AppConfig {

    // 2. Define a bean for Course
    @Bean
    public Course course() {
        // You are creating and returning the object
        return new Course();
    }

    // 3. Define a bean for Student
    @Bean
    public Student student() {
        // Tell Spring to create a Student by calling the course() bean method
        // Spring will "inject" the Course bean into the Student's constructor
        return new Student(course());
    }


}