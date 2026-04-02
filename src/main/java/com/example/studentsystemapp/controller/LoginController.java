package com.example.studentsystemapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    //如果有人用浏览器以 GET 方式访问这个网址，请执行我下面的这段代码。
    public String login() {
        return "login";   // 返回 login.html 模板
    }
}