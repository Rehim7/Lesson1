package com.example.lesson1.service;

import com.example.lesson1.model.AppUser;
import com.example.lesson1.repository.UserRepository;
import com.vaadin.open.App;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public AppUser create( AppUser user) {
        return userRepository.save(user);
    }

    public void delete(AppUser user) {
        userRepository.delete(user);
    }
    public AppUser findByMail(AppUser user) {
        return (AppUser) userRepository.findByMail(String.valueOf(user));
    }



    public AppUser update(Long id,  AppUser appUser) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Task with id " + id + " does not exist"));
    }









}
