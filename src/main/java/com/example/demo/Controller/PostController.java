package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Posts;
import com.example.demo.Entity.Users;
import com.example.demo.Service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PostController {

    @Autowired
    private PostService postService;

    @PostMapping("/post/create")
    public String createPost(@RequestParam String title,
                             @RequestParam String content,
                             HttpSession session) {
        
        Users user = (Users) session.getAttribute("user");
      
        if (user == null) {
            return "redirect:/login";
        }

        Posts post = new Posts();
        post.setTitle(title);
        post.setContent(content);
        post.setUser(user);

        postService.createPost(post);

        return "redirect:/home";
    }
    
    @GetMapping("/post/{id}")
    public String viewPost(@PathVariable Long id,Model model) {

        Posts post = postService.getPostById(id);

        model.addAttribute("post", post);

        return "post-view";
    }
}