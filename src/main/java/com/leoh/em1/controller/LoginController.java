package com.leoh.em1.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @PostMapping("/user/login")
    public String login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model,
            HttpSession session) {

        if (StringUtils.hasText(username) && "123456".equals(password)) {
            session.setAttribute("loginUser", username);
            return "redirect:/emps"; // 登入成功，重導向到主頁路由
        } else {
            model.addAttribute("msg", "用戶名或密碼錯誤！");
            return "index";
        }
    }

    @GetMapping("/user/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // 註銷 Session
        return "redirect:/index.html";
    }
}
