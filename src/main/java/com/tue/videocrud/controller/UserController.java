package com.tue.videocrud.controller;

import com.tue.videocrud.entity.User;
import com.tue.videocrud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserRepository repo;

    @GetMapping("")
    public String list(Model model) {
        List<User> users = repo.findAll();
        model.addAttribute("users", users);
        return "user_list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("user", new User());
        return "user_form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("user", repo.findById(id).orElse(null));
        return "user_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute User u) {
        repo.save(u);
        return "redirect:/users";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/users";
    }
}

