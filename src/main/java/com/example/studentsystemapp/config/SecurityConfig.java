package com.example.studentsystemapp.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
//声明是配置类，不是写业务逻辑的，而是定义bean的
@EnableWebSecurity
//开启web安全功能
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    @Bean
    //相当于注册了一个非常自由的全局大实例，@Autowired一下全局可调用
    public PasswordEncoder passwordEncoder() {
        //PasswordEncoder：Spring Security 框架定义的一个接口
        return new BCryptPasswordEncoder();
        //BCryptPasswordEncoder：该框架提供的一个具体的实现类
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeRequests(auth -> auth
                        .requestMatchers("/register","/login").permitAll()   //放行注册页和登陆页
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        //formLogin：表单登陆
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll()
                );
        return http.build();
    }


}










//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .authorizeRequests(auth -> auth
////                        .antMatchers("/home").permitAll()
//                        .anyRequest().authenticated()
//
//                )
//                .formLogin(form -> form
// //                       .loginPage("/login")
//                        .defaultSuccessUrl("/home",true)
//                        .permitAll());
//        return  http.build();
//    }
//}
//
//
