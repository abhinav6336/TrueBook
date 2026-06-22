package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private PostService postService;

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        model.addAttribute("posts", postService.getHomeFeed());

        return "home";
    }
    @GetMapping("/")
    public String def(HttpSession session, Model model) {
    	return "redirect:/home";
    }
}