package com.kopo.chat.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String chatPage(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        return "chat";
    }
}
