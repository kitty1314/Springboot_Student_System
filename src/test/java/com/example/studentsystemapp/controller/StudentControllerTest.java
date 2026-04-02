package com.example.studentsystemapp.controller; // 建议移到 controller 包下

import com.example.studentsystemapp.entity.Student;
import com.example.studentsystemapp.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(StudentPageController.class)
public class StudentControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockBean
    //因为有上下文，所以需要mock后替代原有的bean
    private StudentRepository studentRepository;
    @Test
    @WithMockUser
    void testList() throws Exception {
        List<Student> mockStudents = List.of(new Student("John", "Doe", "john@test.com", 20));
        when(studentRepository.findAll()).thenReturn(mockStudents);

        mockMvc.perform(get("/students-page"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/list"))
                .andExpect(model().attribute("students", mockStudents));
    }
    @Test
    @WithMockUser
    void testSearch() throws Exception{
        List<Student> mockStudents = List.of(new Student("John", "Doe", "john@test.com", 20));
        when(studentRepository.findByNameContainingOrSurnameContaining("John","John")).thenReturn(mockStudents);
        mockMvc.perform(get("/students-page/search").param("keyword","John"))
                .andExpect(status().isOk())
                .andExpect(view().name("students/list"))
                .andExpect(model().attribute("students", mockStudents));
    }
    @Test
    @WithMockUser
    void testUpdate() throws Exception {
        Student updatedStudent = new Student("UpdatedName", "UpdatedSurname", "updated@test.com", 25);
        // 执行 POST 请求到 /students-page/update/1
        mockMvc.perform(post("/students-page/update/{id}", 1L)
                        .param("name", "UpdatedName")
                        .param("surname", "UpdatedSurname")
                        .param("email", "updated@test.com")
                        .param("age", "25")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/students-page"));

        // 验证 repository 的 save 方法被调用了一次，且传入的 Student 对象的 id 被正确设置为 1
        verify(studentRepository, times(1)).save(argThat(student ->
                student.getId() == 1L &&
                        student.getName().equals("UpdatedName") &&
                        student.getSurname().equals("UpdatedSurname") &&
                        student.getEmail().equals("updated@test.com") &&
                        student.getAge() == 25
        ));

    }

}
