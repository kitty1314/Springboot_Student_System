package com.example.studentsystemapp.repository;

import com.example.studentsystemapp.entity.Student;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    Optional<Student> findByNameAndSurname(String name,String surname);

    boolean existsByNameAndSurname(String name,String surname);
    List<Student> findAllByNameAndSurname(String name,String surname);
    List<Student> findByNameContainingOrSurnameContaining(String name, String surname);
}
