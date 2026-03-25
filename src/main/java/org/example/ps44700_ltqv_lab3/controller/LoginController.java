package org.example.ps44700_ltqv_lab3.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        // Bắt sự kiện đăng nhập thất bại từ Form Login (Database)
        if (error != null) {
            model.addAttribute("message", "Sai tên đăng nhập hoặc mật khẩu!");
        }

        // Bắt sự kiện khi người dùng nhấn Đăng xuất
        if (logout != null) {
            model.addAttribute("message", "Bạn đã đăng xuất thành công!");
        }

        return "login";
    }
}
