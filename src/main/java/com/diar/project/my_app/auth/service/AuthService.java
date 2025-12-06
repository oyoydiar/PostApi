package com.diar.project.my_app.auth.service;

import com.diar.project.my_app.model.User;
import com.diar.project.my_app.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  @Transactional
  public User register(User userRequest) {
    if (userRepository.findByEmail(userRequest.getEmail()).isPresent()) {
      throw new IllegalArgumentException("Email sudah terdaftar.");
    }

    userRequest.setPassword(passwordEncoder.encode(userRequest.getPassword()));

    return userRepository.save(userRequest);
  }

}