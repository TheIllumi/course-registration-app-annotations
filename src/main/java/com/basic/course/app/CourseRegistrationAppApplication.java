package com.basic.course.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.basic.course.app")
public class CourseRegistrationAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseRegistrationAppApplication.class, args);

        // Note: DataLoader (CommandLineRunner) will automatically run after Spring Boot starts
        // It will populate the database with sample data
    }
}