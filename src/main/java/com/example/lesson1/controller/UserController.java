package com.example.lesson1.controller;

import com.example.lesson1.model.AppUser;
import com.example.lesson1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.atmosphere.config.service.Delete;
import org.atmosphere.config.service.Put;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/appuser")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public AppUser createUser(@RequestBody AppUser user) {
        userService.create(user);
        return user;

    }

    @DeleteMapping("/delete")
    public void deleteUser(@RequestBody AppUser user) {
        userService.delete(user);
    }
     @PostMapping("/findby")
    public void findbymail(AppUser user) {
        userService.findByMail(user);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<AppUser> updateTask(@RequestBody AppUser task, @PathVariable Long id) {
        AppUser update = userService.update(id, task);
        return ResponseEntity.ok(update);
    }










}
