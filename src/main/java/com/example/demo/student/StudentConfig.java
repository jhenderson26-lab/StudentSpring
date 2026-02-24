package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static java.time.Month.*;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(
            StudentRepository repository){
        return args -> {
            Student jason = new Student(

                    "Jason",
                    "Ieatmail@gmail.com",
                    LocalDate.of(2006, SEPTEMBER, 21)
            );

            Student Bob = new Student(

                    "Bob",
                    "TheBobMan@gmail.com",
                    LocalDate.of(2000, SEPTEMBER, 21)
            );

            repository.saveAll(
                    List.of(jason, Bob)
            );
        };
    }
}
