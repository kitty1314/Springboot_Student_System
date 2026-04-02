package com.example.studentsystemapp.entity;

import jakarta.persistence.*;

@Entity
//声明这是一个实体类，让Spring把它和数据库关联起来。
@Table (name = "students")
//指定数据库表的名称
public class Student {
@Id
//声明主键，主键唯一
@GeneratedValue(strategy = GenerationType.IDENTITY)
//主键的生成策略。
private Long id;
@Column(nullable = false,length = 100)
// 控制字段
private String name;
@Column(nullable = false,length = 100)
private String surname;
@Column(nullable = false,unique = true)
// unique = true 代表唯一键
private String email;
@Column(nullable = false)
private Integer age;
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public String getName() {
    return name;
}
public void setName(String name) {
    this.name = name;
}
public String getSurname() {
    return surname;
}
public void setSurname(String surname) {
    this.surname = surname;
}
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email = email;
}
public Integer getAge() {
    return age;
}
public void setAge(Integer age) {
    this.age = age;
}
public Student() {

}
public Student(String name, String surname, String email, Integer age) {
    this.name = name;
    this.surname = surname;
    this.email = email;
    this.age = age;
    }
}
