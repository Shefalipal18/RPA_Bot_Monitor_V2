package com.signup_login.project.controller;
  
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.signup_login.project.model.AuthenticationResponse;
import com.signup_login.project.model.User;

import com.signup_login.project.service.AuthenticationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@Validated
@CrossOrigin
public class AuthenticationController {

    @Autowired
    private final AuthenticationService authService;

    public AuthenticationController(AuthenticationService authService) {
        this.authService = authService;
    }

    // @PostMapping("/register")
    // public ResponseEntity<?> register(@Valid @RequestBody User request ,BindingResult result) {
        
    //     if (result.hasErrors()) {
    //         // Return all validation errors
    //         StringBuilder errorMessages = new StringBuilder();
    //         result.getAllErrors().forEach(error -> {
    //             errorMessages.append(error.getDefaultMessage()).append("\n");
    //         });
    //         return ResponseEntity.badRequest().body(errorMessages.toString());
    //     }

    
    //     return authService.register(request);
    // }
    @PostMapping("/register")
    public ResponseEntity<?> register(
        @Valid @RequestBody User request, BindingResult result
    ) {
        if (result.hasErrors()) {
            StringBuilder errorMessages = new StringBuilder();
            result.getAllErrors().forEach(error -> {
                errorMessages.append(error.getDefaultMessage()).append("\n");
            });
            return ResponseEntity.badRequest().body(errorMessages.toString());
        }
        AuthenticationResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
        @RequestBody User request
    ) {
        return ResponseEntity.ok(authService.authenticate(request));
    }
}


    
    

