// CustomUserDetailsService.java

package com.example.onlinevotingsystem.service;

import com.example.onlinevotingsystem.entity.Voter;
import com.example.onlinevotingsystem.repository.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private VoterRepository voterRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Voter voter = voterRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Voter not found with email: " + email));

        List<SimpleGrantedAuthority> authorities = Collections.singletonList(
            new SimpleGrantedAuthority(voter.isAdmin() ? "ROLE_ADMIN" : "ROLE_VOTER")
        );

        return new User(voter.getEmail(), voter.getPassword(), authorities);
    }
}