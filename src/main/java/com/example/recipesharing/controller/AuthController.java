package com.example.recipesharing.controller;

import com.example.recipesharing.dto.JwtResponse;
import com.example.recipesharing.dto.LoginRequest;
import com.example.recipesharing.dto.RegisterRequest;
import com.example.recipesharing.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        String msg = authService.register(req);
        return ResponseEntity.ok().body(msg);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String token = authService.login(req.getUsername(), req.getPassword());
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
