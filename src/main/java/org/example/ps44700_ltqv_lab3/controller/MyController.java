package org.example.ps44700_ltqv_lab3.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {



    @GetMapping("/user/info")
    public String userInfo(Model model, Authentication auth) {
        if (auth instanceof OAuth2AuthenticationToken oauthToken) {
            // Trường hợp đăng nhập bằng Google
            var principal = oauthToken.getPrincipal();
            model.addAttribute("username", principal.getAttribute("name"));
            model.addAttribute("email", principal.getAttribute("email"));
            model.addAttribute("method", "Google Account");
        } else {
            // Trường hợp đăng nhập bằng Database (Lab 2)
            model.addAttribute("username", auth.getName());
            model.addAttribute("email", "Local User");
            model.addAttribute("method", "Database");
        }
        return "user-info";
    }
}
