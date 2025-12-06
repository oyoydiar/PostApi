package com.diar.project.my_app.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PostRequest {

  @NotBlank(message = "Konten tidak boleh kosong")
  @Size(min = 10, message = "Konten minimal 10 karakter")
  private String content;

}