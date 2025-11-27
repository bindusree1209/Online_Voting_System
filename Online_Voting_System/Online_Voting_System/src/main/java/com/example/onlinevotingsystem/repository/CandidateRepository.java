
package com.example.onlinevotingsystem.repository;



import com.example.onlinevotingsystem.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    // Optional: fetch candidates sorted by votes
    List<Candidate> findAllByOrderByVoteCountDesc();
}
