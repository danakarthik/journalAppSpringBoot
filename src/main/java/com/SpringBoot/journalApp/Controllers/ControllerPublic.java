package com.SpringBoot.journalApp.Controllers;

import com.SpringBoot.journalApp.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.SpringBoot.journalApp.Service.UserService;

@RestController
@RequestMapping("/public")
public class ControllerPublic {
    @Autowired
    private UserService userService;
    @GetMapping
    public String ok()
    {
        return "ok";
    }
    //69443598d9cfbd20dfab8470
    @PostMapping("/create-user")
    public void createUser(@RequestBody User user)
    {
        userService.saveNewEntry(user);
    }
}
