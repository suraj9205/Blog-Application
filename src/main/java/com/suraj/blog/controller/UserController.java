package com.suraj.blog.controller;

import com.suraj.blog.entity.User;
import com.suraj.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
   public ResponseEntity<User> CraeteUser(@RequestBody User user) {

        User usercreated = userService.createUser(user);

        return new ResponseEntity<>(usercreated, HttpStatus.CREATED);

    }

    @GetMapping("/user/{id)")
    public ResponseEntity<User> findUserById(@PathVariable("id") Integer userid) {

        User userbyId = userService.getUserbyId(userid);

        if(userid != null){
             return  new ResponseEntity<>(userbyId,HttpStatus.FOUND);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        
    }


}
