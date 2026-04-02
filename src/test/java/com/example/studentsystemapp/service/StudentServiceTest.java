package com.example.studentsystemapp.service;

import com.example.studentsystemapp.entity.User;
import com.example.studentsystemapp.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
//类声明和扩展，告诉 JUnit 5 使用 Mockito 的扩展，这样 Mockito 的注解（如 @Mock、@InjectMocks）才能生效。
//
class CustomUserDetailsServiceTest {

    @Mock
    private UserRepository userRepository;
    //@Mock 模拟依赖，创造一个UserRepository 的模拟对象，这样可以在不去真正连接数据库的情况下测试

    @InjectMocks
    private CustomUserDetailsService userDetailsService;
    //@InjectMocks：告诉 Mockito 创建一个 CustomUserDetailsService 的真实实例，
    // 并将上面模拟的 userRepository 自动注入到它的构造方法或字段中（模拟依赖注入）。

    @Test

    void testLoadUserByUsername_UserFound() {
        User user = new User();
        user.setUsername("admin");
        user.setPassword("encodedPassword");
        user.setRole("ROLE_ADMIN");
        Mockito.when(userRepository.findByUsername("admin")).thenReturn(Optional.of(user));

        UserDetails details = userDetailsService.loadUserByUsername("admin");

        Assertions.assertEquals("admin", details.getUsername());
        Assertions.assertTrue(details.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
    }
}