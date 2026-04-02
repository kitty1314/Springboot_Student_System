package com.example.studentsystemapp.repository;
import com.example.studentsystemapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


//Repository用来处理所有数据库相关的东西
//一般情况是controller接到请求，调用Repository，Repository返回数据

public interface StudentRepository extends JpaRepository<Student,Long> {
    //extends JpaRepository<Student, Long>会自动生成一个有增删改查的实现类，
    Optional<Student> findByNameAndSurname(String name,String surname);

    //方法名即sql的（语义化编程）
    /*find...By：代表这是一个查询操作（SELECT）。

    Name：对应 Student 实体类里的 name 属性。

    And：逻辑连接符，对应 SQL 里的 AND。

    Surname：对应实体类里的 surname 属性。

    Containing：对应 SQL 里的 LIKE %...%。

    eg. findByNameAndSurname("张", "三")
    SELECT * FROM students WHERE name = '张' AND surname = '三';

    eg.findByNameContainingOrSurnameContaining("张", "王")
    SELECT * FROM students WHERE name LIKE '%张%' OR surname LIKE '%王%';


     */

    boolean existsByNameAndSurname(String name,String surname);
    List<Student> findAllByNameAndSurname(String name,String surname);
    //
    List<Student> findByNameContainingOrSurnameContaining(String name, String surname);
}
