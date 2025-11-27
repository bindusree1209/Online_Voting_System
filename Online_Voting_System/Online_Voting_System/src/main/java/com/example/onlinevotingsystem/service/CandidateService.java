package com.example.onlinevotingsystem.service;

import com.example.onlinevotingsystem.entity.Candidate;
import com.example.onlinevotingsystem.repository.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    // Get all candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // Increment vote count for a candidate
    @Transactional
    public Candidate voteForCandidate(Long candidateId) {
        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found"));
        candidate.setVoteCount(candidate.getVoteCount() + 1);
        return candidateRepository.save(candidate);
    }

    // Get candidates sorted by vote count (for results)
    public List<Candidate> getResults() {
        return candidateRepository.findAllByOrderByVoteCountDesc();
    }
}
