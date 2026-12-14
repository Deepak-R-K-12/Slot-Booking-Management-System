package com.slotbooking.service;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.slotbooking.dto.AuthResponse;
import com.slotbooking.dto.LoginRequest;
import com.slotbooking.dto.RegisterRequest;
import com.slotbooking.exception.ApiException;
import com.slotbooking.model.Role;
import com.slotbooking.model.User;
import com.slotbooking.repository.UserRepository;
import com.slotbooking.security.JwtService;
@Service public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager auth;private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,AuthenticationManager auth,JwtService jwt){this.users=users;this.encoder=encoder;this.auth=auth;this.jwt=jwt;}
 public AuthResponse register(RegisterRequest r){String email=r.email().toLowerCase();if(users.existsByEmail(email))throw new ApiException(HttpStatus.CONFLICT,"Email is already registered");User u=users.save(new User(r.name(),email,encoder.encode(r.password()),Role.USER));var principal=org.springframework.security.core.userdetails.User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).build();return response(u,jwt.generateToken(principal));}
 public AuthResponse login(LoginRequest r){auth.authenticate(new UsernamePasswordAuthenticationToken(r.email().toLowerCase(),r.password()));User u=users.findByEmail(r.email().toLowerCase()).orElseThrow();var principal=org.springframework.security.core.userdetails.User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole().name()).build();return response(u,jwt.generateToken(principal));}
 private AuthResponse response(User u,String token){return new AuthResponse(token,"Bearer",u.getId(),u.getName(),u.getEmail(),u.getRole().name());}

}
