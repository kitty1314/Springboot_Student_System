package com.example.studentsystemapp.controller;
import com.example.studentsystemapp.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.studentsystemapp.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentRepository studentRepository;
    @GetMapping("/search")
    public List<Student> search(@RequestParam String name, @RequestParam String surname){
        return studentRepository.findAllByNameAndSurname(name,surname);
    }
    @GetMapping("GET /students")
    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }
}
