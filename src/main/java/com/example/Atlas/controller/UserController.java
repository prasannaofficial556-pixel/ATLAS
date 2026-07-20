package com.example.Atlas.controller;
import com.example.Atlas.service.UserService;

import com.example.Atlas.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;


@Controller
public class UserController {

    @Autowired
    public UserService ue;
    @GetMapping("/splash")
    public String splashScreen() {
        return "splash";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        List<UserEntity> users = ue.getdetails();  // This returns a List

        if (!users.isEmpty()) {
            model.addAttribute("name", users.get(0).getName());  // get first user
        } else {
            model.addAttribute("name", "Guest");  // fallback
        }

        return "home";  // load home.html
    }



    @PostMapping("/user")
    @ResponseBody
    public UserEntity createUser(@RequestBody UserEntity user) {
        return ue.saveUser(user);
    }
@ResponseBody
    @GetMapping
   public List<UserEntity> show() {

       return ue.getdetails();


    }
}
