package com.example.LoggingModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/Users")
public class UserController {
    private static final Logger logger= LoggerFactory.getLogger(UserController.class);

    @Autowired
    UserService userService;


    @GetMapping
    public List<User> getUser(){
        logger.info("API call: Get all user");
        return userService.getUser();
    }


    @PostMapping
    public String createUser(@RequestBody User user){
        userService.createUser(user);
        logger.info("API call: Create user");
        return  "user created";
    }




}

