package com.example.studentsystemapp.controller;

import com.example.studentsystemapp.entity.Student;
import com.example.studentsystemapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students-page")   // ① 类上要用 @RequestMapping 指定基础路径
public class StudentPageController {

    @Autowired
    private StudentRepository studentRepository;

    // 显示所有学生
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "students/list";
    }

    // 显示新增表单
    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public String newForm(Model model) {
        model.addAttribute("student", new Student());   // ② 属性名应为 "student"
        return "students/form";
    }

    // 显示编辑表单
    @GetMapping("/edit/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("无效学生ID: " + id));
        model.addAttribute("student", student);
        return "students/form";
    }

    // 处理更新
    @PostMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public String update(@PathVariable Long id, @ModelAttribute Student student) {
        student.setId(id);
        studentRepository.save(student);
        return "redirect:/students-page";
    }

    // 处理新增提交（如果你还没有这个方法，需要加上）
    @PostMapping
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public String save(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/students-page";
    }

    // 处理删除（可选）
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    public String delete(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/students-page";
    }
    @GetMapping("/search")
    public String search(@RequestParam(required = false)String keyword, Model model) {
        List<Student> students;
        if(keyword == null || keyword.trim().isEmpty()){
            students = studentRepository.findAll();
        }
        else{
            students = studentRepository.findByNameContainingOrSurnameContaining(keyword,keyword);
        }
        model.addAttribute("students", students);
        return "students/list";
    }
}