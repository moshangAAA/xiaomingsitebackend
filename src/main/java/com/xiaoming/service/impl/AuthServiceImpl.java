package com.xiaoming.service.impl;

import com.xiaoming.dto.LoginRequest;
import com.xiaoming.dto.SignupRequest;
import com.xiaoming.dto.response.AuthResponse;
import com.xiaoming.entity.Role;
import com.xiaoming.entity.User;
import com.xiaoming.enums.RoleEnum;
import com.xiaoming.enums.StatusEnum;
import com.xiaoming.repository.RoleRepository;
import com.xiaoming.repository.UserRepository;
import com.xiaoming.service.AuthService;
import com.xiaoming.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

        private final UserRepository userRepository;
        private final RoleRepository roleRepository;
        private final PasswordEncoder passwordEncoder;
        private final AuthenticationManager authenticationManager;
        private final JwtUtil jwtUtil;

        @Override
        @Transactional
        public AuthResponse signup(SignupRequest request) {
                log.info("Registering new user: {}", request.getUsername());
                // 1. Strict Business Validations
                if (userRepository.existsByUsername(request.getUsername()))
                        throw new IllegalArgumentException("Username is already taken");

                if (userRepository.existsByEmail(request.getEmail()))
                        throw new IllegalArgumentException("Email is already in use");

                if (userRepository.existsByPhone(request.getPhone()))
                        throw new IllegalArgumentException("Phone number is already registered to another account");

                // 2. Fetch the default USER role
                Role userRole = roleRepository.findByCode(RoleEnum.USER)
                                .orElseThrow(() -> new IllegalArgumentException(
                                                "Default USER role not found in database."));
                Set<Role> roles = new HashSet<>();
                roles.add(userRole);

                // 3. Map DTO bounds to core Entity and Hash Password
                User newUser = User.builder()
                                .username(request.getUsername())
                                .email(request.getEmail())
                                .phone(request.getPhone())
                                .password(passwordEncoder.encode(request.getPassword()))
                                .status(StatusEnum.ENABLED)
                                .roles(roles)
                                .build();

                // 4. Save to DB
                userRepository.save(newUser);

                // 5. Generate Token and Return
                String token = jwtUtil.generateToken(newUser);
                return AuthResponse.builder()
                                .token(token)
                                .username(newUser.getUsername())
                                .message("User registered successfully")
                                .build();
        }

        @Override
        public AuthResponse login(LoginRequest request) {
                log.info("Authenticating user: {}", request.getUsername());

                // 1. Trigger Spring Security authentication validator
                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getUsername(), request.getPassword()));

                // 2. If successful, fetch a user and generate a token
                User user = userRepository.findByUsername(request.getUsername())
                                .orElseThrow(() -> new IllegalArgumentException("User not found"));

                String token = jwtUtil.generateToken(user);

                return AuthResponse.builder()
                                .token(token)
                                .username(user.getUsername())
                                .message("Login successful")
                                .build();
        }
}
