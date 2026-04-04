package com.example.studentsystemapp.repository;

import com.example.studentsystemapp.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest

class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void testFindByNameContainingOrSurnameContaining() {
        studentRepository.save(new Student("John", "Doe", "john@test.com", 20));
        studentRepository.save(new Student("Jane", "Smith", "jane@test.com", 22));

        List<Student> result = studentRepository.findByNameContainingOrSurnameContaining("oh", "oh");
        // 注意：只有 "John" 的 name 包含 "oh"，"Smith" 不包含，所以应该只返回 1 条
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("John");
    }
}