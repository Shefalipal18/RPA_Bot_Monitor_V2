package com.signup_login.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.signup_login.project.model.AuthenticationResponse;
import com.signup_login.project.model.User;
import com.signup_login.project.repository.UserRepository;

@Service
public class AuthenticationService {
    @Autowired
    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    private final JWTService jwtService;

    private final AuthenticationManager authenticationManager;

     public AuthenticationService(UserRepository repository, PasswordEncoder passwordEncoder, JWTService jwtService,
            AuthenticationManager authenticationManager) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public ResponseEntity<?> register(User request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        user = repository.save(user);
        return ResponseEntity.ok("User Registered Successfully");
     }

     public AuthenticationResponse authenticate(User request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(), 
                request.getPassword()
                )
        ); 

        User user = repository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtService.generateToken(user);

        return new AuthenticationResponse(token);

     }
}
