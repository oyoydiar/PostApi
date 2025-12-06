package com.diar.project.my_app.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

  @NotBlank(message = "Nama tidak boleh kosong")
  private String name;

  @Email(message = "Format email tidak valid")
  @NotBlank(message = "Email tidak boleh kosong")
  private String email;

  @NotBlank(message = "Password tidak boleh kosong")
  @Size(min = 6, message = "Password minimal 6 karakter")
  private String password;
}