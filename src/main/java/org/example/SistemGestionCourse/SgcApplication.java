package org.example.SistemGestionCourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "org.example.SistemGestionCourse")
@EntityScan(basePackages = "org.example.SistemGestionCourse.domain.model")
@EnableJpaRepositories(basePackages = "org.example.SistemGestionCourse.infraestructure.repository.jpa")
public class SgcApplication {

    public static void main(String[] args) {
        SpringApplication.run(SgcApplication.class, args);
    }
}
