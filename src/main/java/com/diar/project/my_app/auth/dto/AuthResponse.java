package com.diar.project.my_app.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {

  private String token;
  private String type = "Bearer";
  private Long id;
  private String email;
}