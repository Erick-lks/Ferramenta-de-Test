package com.Ferramentas.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.desktop.UserSessionEvent;
import java.util.List;

@RestController
@RequestMapping
public class UserController {
    @Autowired
private UserService userService;

    @PostMapping("/users")
    public List<User> createUser (@RequestBody User user){
        return userService.create(user);
    }


}
