package com.users.user.user_details.controller;

import com.users.user.user_details.model.Users;
import com.users.user.user_details.repo.UserRepositary;
import com.users.user.user_details.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user/")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/test")
    public String restApi(){
        return "Api tested";
    }

    @PostMapping("/create")
    public Users createUser(@RequestBody Users users){

        return  userService.createUser(users);
    }
    @GetMapping("/users")
    public List<Users> getUsers(){
        return userService.getUsers();
    }

    @GetMapping("/user")
    public Users getUserById(@PathVariable Integer user_id){
        return userService.getUserById(user_id);
    }
}
