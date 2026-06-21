package com.example.demo.Controller;

import org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Users;
import com.example.demo.Repository.UsersRepository;
import com.example.demo.Service.AccountService;

import jakarta.servlet.http.HttpSession;


@Controller
public class AccountController {
	@Autowired
	AccountService accrec;
	@GetMapping("/signup")
	public String showSignUp(Model model) {
		model.addAttribute("user",new Users());
		return "signup";
	}
	@PostMapping("/signup")
	public String signup(@ModelAttribute Users user,Model model) {
		String username = user.getUsername();
		if(accrec.doesExist(username)) {
		model.addAttribute("user", user);
		model.addAttribute("error","Username already exists");
		return "signup";
		}
		model.addAttribute("user", user);
		accrec.saveUser(user);
		return "home";
	}
	@GetMapping("/login")
	public String showLogin(Model model) {
		model.addAttribute("user",new Users());
		return "login";
	}
	@PostMapping("/login")
	public String login(@ModelAttribute Users user,HttpSession session ,  Model model) {
		Users loggedUser = accrec.login(user);
		if(loggedUser!=null){
			session.setAttribute("user",loggedUser);
			return "redirect:/home";
		}
		else {
			model.addAttribute("user",new Users());
			model.addAttribute("error","Invalid username or password");
			return "login";
		}
	}
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
