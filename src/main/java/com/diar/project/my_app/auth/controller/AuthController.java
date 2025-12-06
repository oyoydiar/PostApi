package com.diar.project.my_app.auth.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.diar.project.my_app.auth.dto.AuthResponse;
import com.diar.project.my_app.auth.dto.LoginRequest;
import com.diar.project.my_app.auth.dto.RegisterRequest;
import com.diar.project.my_app.auth.service.AuthService;
import com.diar.project.my_app.model.User;
import com.diar.project.my_app.util.JwtUtil;
import com.diar.project.my_app.util.ResponseHandler;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;
  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;

  @PostMapping("/register")
  public ResponseEntity<Object> register(@Valid @RequestBody RegisterRequest request) {
    try {
      User userRequest = new User();
      userRequest.setName(request.getName());
      userRequest.setEmail(request.getEmail());
      userRequest.setPassword(request.getPassword());

      User registeredUser = authService.register(userRequest);
      registeredUser.setPassword(null);

      return ResponseHandler.generateResponse(HttpStatus.CREATED, "success", "User berhasil didaftarkan.",
          registeredUser);
    } catch (IllegalArgumentException e) {
      return ResponseHandler.generateResponse(HttpStatus.BAD_REQUEST, "fail", e.getMessage(), null);
    } catch (Exception e) {
      return ResponseHandler.generateResponse(HttpStatus.INTERNAL_SERVER_ERROR, "error",
          "Terjadi kesalahan server saat registrasi.",
          null);
    }
  }

  @PostMapping("/login")
  public ResponseEntity<Object> login(@Valid @RequestBody LoginRequest request) {
    try {
      Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

      User user = (User) authentication.getPrincipal();
      final String jwt = jwtUtil.generateToken(user);

      AuthResponse response = new AuthResponse(jwt, "Bearer", user.getId(), user.getEmail());

      return ResponseHandler.generateResponse(HttpStatus.OK, "success", "Login berhasil.", response);

    } catch (Exception e) {
      return ResponseHandler.generateResponse(HttpStatus.UNAUTHORIZED, "fail", "Email atau password tidak valid.",
          null);
    }
  }
}