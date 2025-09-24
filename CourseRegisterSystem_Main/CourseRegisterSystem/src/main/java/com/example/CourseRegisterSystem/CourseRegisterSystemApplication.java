package com.example.CourseRegisterSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class
CourseRegisterSystemApplication {

	public static void main(String[] args) {
		 ApplicationContext context= SpringApplication.run(CourseRegisterSystemApplication.class, args);

        System.out.println("Hello");
	}

}
