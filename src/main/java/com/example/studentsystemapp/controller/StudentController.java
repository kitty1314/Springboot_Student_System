package com.example.studentsystemapp.controller;
import com.example.studentsystemapp.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.studentsystemapp.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
//@Controller 和 @ResponseBody 的结合体。
//告诉 Spring，“这个类里的所有方法，返回的都是数据（比如 JSON），而不是一个 HTML 页面”。

public class StudentController {
    @Autowired
    private StudentRepository studentRepository;
    @GetMapping("/search")
    //条件查询接口 /search是定义路径的，意思是当用户访问/search时触发

    public List<Student> search(@RequestParam String name, @RequestParam String surname){
        //@RequestParam：获取 URL 里的参数。 例子：用户访问 localhost:8080/search?name=张&surname=三
        // Spring 会自动把 name 赋值给变量 name，把 surname 赋值给变量 surname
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
