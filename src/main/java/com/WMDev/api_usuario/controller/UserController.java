package com.WMDev.api_usuario.controller;

import com.WMDev.api_usuario.business.UserService;
import com.WMDev.api_usuario.infrastructure.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> saveUser(@RequestBody User user){
        return ResponseEntity.ok().body(userService.saveUser(user));
    }

    @GetMapping
    public ResponseEntity<List<User>> findUsers(){
        return ResponseEntity.ok().body(userService.findUsers());
    }

    @PutMapping
    public ResponseEntity <User> updateUser(@RequestBody User user){
        return ResponseEntity.ok().body(userService.updateUsers(user));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUser(@RequestParam("id") String id){
        userService.deleteUser(id);
        return ResponseEntity.accepted().build();
    }
}
