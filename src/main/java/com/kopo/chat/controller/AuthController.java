package com.kopo.chat.controller;

import com.kopo.chat.entity.User;
import com.kopo.chat.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error != null) model.addAttribute("error", "아이디 또는 비밀번호가 틀렸습니다.");
        if (logout != null) model.addAttribute("message", "로그아웃 되었습니다.");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {
        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "register";
        }
        userRepository.save(new User(username, passwordEncoder.encode(password)));
        return "redirect:/login?registered";
    }
}
