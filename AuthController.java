package com.minijira.taskmanager.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.*;
import lombok.RequiredArgsConstructor;
import com.minijira.taskmanager.dto.RegisterRequest;
import com.minijira.taskmanager.dto.LoginRequest;
import com.minijira.taskmanager.service.UserService;
import com.minijira.taskmanager.jwt.JwtService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        String result = userService.registerUser(request);


        if (result.equals("Email already registered")) {
            return ResponseEntity.status(409).body(result);
        }

       
        return ResponseEntity.status(201).body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException e) {
           
            return ResponseEntity.status(401).body("Invalid email or password");
        }


        String token = jwtService.generateToken(request.getEmail());
        return ResponseEntity.ok().body(java.util.Map.of("token", token));
    }
}