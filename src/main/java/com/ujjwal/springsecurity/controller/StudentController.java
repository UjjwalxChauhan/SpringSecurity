package com.ujjwal.springsecurity.controller;
import jakarta.servlet.http.HttpServletRequest;
import com.ujjwal.springsecurity.model.Student;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class StudentController {
    List<Student> students = new ArrayList<>(List.of(
            new Student(1,"Ujjwal","java"),
            new Student(2,"Anshul","Frontend")
    ));

    @GetMapping("csrf-token")
    private CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping("students")
    private List<Student> getStudents(){
        return students;
    }

    @PostMapping("students")
    private void addStudent(@RequestBody Student student){
        students.add(student);
    }

}
