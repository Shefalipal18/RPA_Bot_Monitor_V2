package com.signup_login.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

    // public ResponseEntity<?> register(User request) {
    //     User user = new User();
    //     user.setFirstName(request.getFirstName());
    //     user.setLastName(request.getLastName());
    //     user.setUsername(request.getUsername());
    //     user.setPassword(passwordEncoder.encode(request.getPassword()));
    //     user.setRole(request.getRole());

    //     user = repository.save(user);
        
    //     return ResponseEntity.ok("User Registered Successfully");
    //  }
    public AuthenticationResponse register(User request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        user = repository.save(user);

        String token = jwtService.generateToken(user);
        return new AuthenticationResponse (token);
     }

    // public ResponseEntity<?> authenticate(User request) {
    // Authentication authentication=  authenticationManager.authenticate(
    //         new UsernamePasswordAuthenticationToken(
    //             request.getUsername(), 
    //             request.getPassword()
    //             )
    //     ); 
    //     if(authentication.isAuthenticated()){
    //         System.out.println("Login Successfully");
    //         User user = repository.findByUsername(request.getUsername()).orElseThrow();
    //         String token = jwtService.generateToken(user);
    
    //         return ResponseEntity.ok().body(token);
    //     }


    //     return ResponseEntity.badRequest().body("Invalid Credential");

    //  }
    // public AuthenticationResponse authenticate(User request) {
    //     authenticationManager.authenticate(
    //         new UsernamePasswordAuthenticationToken(
    //             request.getUsername(), 
    //             request.getPassword()
    //             )
    //     ); 

    //     User user = repository.findByUsername(request.getUsername()).orElseThrow();
    //     String token = jwtService.generateToken(user);

    //     return new AuthenticationResponse(token);

    //  }
    public ResponseEntity<?> authenticate(User request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            // Set authentication in the security context
            SecurityContextHolder.getContext().setAuthentication(authentication);

            if (authentication.isAuthenticated()) {
                System.out.println("Login Successfully");
                
                // Load user details and generate token
                User user = repository.findByUsername(request.getUsername())
                        .orElseThrow(() -> new RuntimeException("User not found"));

                String token = jwtService.generateToken(user);
                
                // Return the token as part of the response
                return ResponseEntity.ok().body(token);
            } else {
                return ResponseEntity.badRequest().body("Invalid credentials");
            }

        } catch (Exception e) {
            // Log and handle the exception
            return ResponseEntity.status(401).body("Authentication failed: " + e.getMessage());
        }
    }
}
