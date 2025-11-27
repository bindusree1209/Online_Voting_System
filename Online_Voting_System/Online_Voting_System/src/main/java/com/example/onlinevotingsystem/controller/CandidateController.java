package com.example.onlinevotingsystem.controller;

import com.example.onlinevotingsystem.entity.Candidate;
import com.example.onlinevotingsystem.entity.Voter;
import com.example.onlinevotingsystem.service.CandidateService;
import com.example.onlinevotingsystem.service.VoterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map; // Import the Map class

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private VoterService voterService;

    // The JWT filter protects this endpoint automatically. No manual checks needed.
    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        List<Candidate> candidates = candidateService.getAllCandidates();
        return ResponseEntity.ok(candidates);
    }

    // Spring Security provides the logged-in user's details via the Principal object.
    @PostMapping("/{id}/vote")
    public ResponseEntity<?> voteForCandidate(@PathVariable Long id, Principal principal) {
        // Get the currently logged-in voter securely
        Voter voter = voterService.findByEmail(principal.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Voter not found from token."));

        if (voter.isHasVoted()) {
            // =========== THIS IS THE FIX ===========
            // Wrap the error message in a Map to return a JSON object
            return ResponseEntity.badRequest().body(Map.of("message", "Error: You have already voted."));
        }

        try {
            Candidate updatedCandidate = candidateService.voteForCandidate(id);
            voter.setHasVoted(true);
            voterService.updateVoter(voter);
            return ResponseEntity.ok(updatedCandidate);
        } catch (IllegalArgumentException e) {
            // Also update this error message to be consistent
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}