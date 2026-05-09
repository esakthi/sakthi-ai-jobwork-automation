package com.sakthi.jobwork.service;

import com.sakthi.jobwork.dto.AuthRequest;
import com.sakthi.jobwork.dto.AuthResponse;
import com.sakthi.jobwork.dto.RegisterRequest;
import com.sakthi.jobwork.entity.Organization;
import com.sakthi.jobwork.entity.User;
import com.sakthi.jobwork.repository.OrganizationRepository;
import com.sakthi.jobwork.repository.UserRepository;
import com.sakthi.jobwork.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        Organization organization = new Organization();
        organization.setName(request.getOrganizationName());
        organization = organizationRepository.save(organization);

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole("ADMIN");
        user.setOrganizationId(organization.getId());
        userRepository.save(user);

        return authenticate(AuthRequest.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .build());
    }

    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String jwtToken = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        Collections.emptyList()
                ),
                user.getOrganizationId()
        );

        return AuthResponse.builder()
                .token(jwtToken)
                .username(user.getUsername())
                .role(user.getRole())
                .organizationId(user.getOrganizationId())
                .build();
    }
}
