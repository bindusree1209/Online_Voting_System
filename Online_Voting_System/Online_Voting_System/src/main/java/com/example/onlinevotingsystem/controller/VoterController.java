package com.example.onlinevotingsystem.controller;

import com.example.onlinevotingsystem.entity.Voter;
import com.example.onlinevotingsystem.service.VoterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/voters")
public class VoterController {

    @Autowired
    private VoterService voterService;

    // Register a voter (public endpoint)
    @PostMapping("/register")
    public ResponseEntity<?> registerVoter(@RequestBody Voter voter) {
        Voter registeredVoter = voterService.registerVoter(voter);
        return ResponseEntity.status(201).body(registeredVoter);
    }

    // Get logged-in voter details (protected endpoint)
    // Spring Security provides the logged-in user via the Principal object.
    @GetMapping("/me")
    public ResponseEntity<?> getLoggedInVoterDetails(Principal principal) {
        Voter voter = voterService.findByEmail(principal.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Voter not found."));
        return ResponseEntity.ok(voter);
    }
}