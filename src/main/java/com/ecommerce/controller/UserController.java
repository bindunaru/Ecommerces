package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.entity.User;
import com.ecommerce.service.UserService;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home()
    {
    	return "home";
    }

    @GetMapping("/register")
    public String showRegister() 
    {
    	return "register"; 
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        userService.register(user);
        model.addAttribute("msg","Registration Successful!");
        return "login";
    }
    @GetMapping("/login")
    public String showLogin()
    {
        return "login";
    }
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) 
    {
        User user = userService.login(email, password);
        if(user == null)
        {
            model.addAttribute("error","Invalid credentials");
            return "login";
        }
        if (!user.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid Password");
            return "login";
        }
        session.setAttribute("userId", user.getId());
        return "redirect:/search";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) 
    {
        session.invalidate();
        return "redirect:/login";
    }
}