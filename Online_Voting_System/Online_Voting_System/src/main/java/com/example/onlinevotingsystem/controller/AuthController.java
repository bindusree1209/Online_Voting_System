// AuthController.java

package com.example.onlinevotingsystem.controller;

import com.example.onlinevotingsystem.entity.Voter;
import com.example.onlinevotingsystem.service.JwtTokenService;
import com.example.onlinevotingsystem.service.VoterService; // <-- You will need this
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private VoterService voterService; // Assuming you have a VoterService

    // This DTO helps receive JSON from the frontend
    public static class LoginRequest {
        public String email;
        public String password;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email, loginRequest.password)
        );

        // This is the correct way to get your user object
        Voter voter = voterService.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Voter not found"));

        String token = jwtTokenService.generateToken(voter);

        return ResponseEntity.ok(Map.of("token", token));
    }
}