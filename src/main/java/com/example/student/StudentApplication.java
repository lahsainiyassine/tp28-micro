package com.example.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class StudentApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }
}

record Student(Long id, String name, String email) {}

@RestController
@RequestMapping("/api/students")
class StudentController {
    private final List<Student> students = new ArrayList<>(List.of(
            new Student(1L, "Yassine", "yassine@example.com")
    ));

    @GetMapping
    public List<Student> all() {
        return List.copyOf(students);
    }

    @PostMapping
    public Student add(@RequestBody Student student) {
        students.add(student);
        return student;
    }
}
