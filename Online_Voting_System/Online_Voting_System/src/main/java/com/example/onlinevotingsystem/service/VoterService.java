package com.example.onlinevotingsystem.service;

import com.example.onlinevotingsystem.entity.Voter;
import com.example.onlinevotingsystem.repository.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

@Service
public class VoterService {

    @Autowired
    private VoterRepository voterRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Register a new voter
    public Voter registerVoter(Voter voter) {
        if(voterRepository.findByEmail(voter.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }
        // Hash password before saving
        voter.setPassword(passwordEncoder.encode(voter.getPassword()));
        return voterRepository.save(voter);
    }

    // Find a voter by email (for login)
    public Optional<Voter> findByEmail(String email) {
        return voterRepository.findByEmail(email);
    }

    // Update voter details
    public Voter updateVoter(Voter voter) {
        return voterRepository.save(voter);
    }

    // Get currently logged in voter
    public Voter getLoggedInVoter() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return voterRepository.findByEmail(email).orElse(null);
    }
}
