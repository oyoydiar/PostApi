package com.diar.project.my_app.post.controller;

import com.diar.project.my_app.model.Post;
import com.diar.project.my_app.model.User;
import com.diar.project.my_app.post.dto.PostRequest;
import com.diar.project.my_app.post.service.PostService;
import com.diar.project.my_app.util.ResponseHandler;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

  private final PostService postService;

  @GetMapping()
  public ResponseEntity<Object> getAllPosts() {
    List<Post> posts = postService.findAll();
    return ResponseHandler.generateResponse(HttpStatus.OK, "success", "List data post berhasil diambil.", posts);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Object> getPostById(@PathVariable Long id) {
    try {
      Post post = postService.findById(id);
      return ResponseHandler.generateResponse(HttpStatus.OK, "success", "Post ditemukan.", post);
    } catch (RuntimeException e) {
      return ResponseHandler.generateResponse(HttpStatus.NOT_FOUND, "fail", e.getMessage(), null);
    }
  }

  @PostMapping
  public ResponseEntity<Object> createPost(@Valid @RequestBody PostRequest request,
      @AuthenticationPrincipal User author) {
    Post post = new Post();
    post.setContent(request.getContent());
    Post createdPost = postService.createPost(post, author);
    return ResponseHandler.generateResponse(HttpStatus.CREATED, "success", "Post berhasil dibuat.", createdPost);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Object> updatePost(@PathVariable Long id,
      @RequestBody Post postDetails,
      @AuthenticationPrincipal User user) {
    try {
      Post updatedPost = postService.updatePost(id, postDetails, user);
      return ResponseHandler.generateResponse(HttpStatus.OK, "success", "Post berhasil diperbarui.", updatedPost);
    } catch (SecurityException e) {
      return ResponseHandler.generateResponse(HttpStatus.FORBIDDEN, "fail", e.getMessage(), null);
    } catch (RuntimeException e) {
      return ResponseHandler.generateResponse(HttpStatus.NOT_FOUND, "fail", e.getMessage(), null);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Object> deletePost(@PathVariable Long id, @AuthenticationPrincipal User user) {
    try {
      postService.deletePost(id, user);
      return ResponseHandler.generateResponse(HttpStatus.OK, "success", "Post berhasil dihapus.", null);
    } catch (SecurityException e) {
      return ResponseHandler.generateResponse(HttpStatus.FORBIDDEN, "fail", e.getMessage(), null);
    } catch (RuntimeException e) {
      return ResponseHandler.generateResponse(HttpStatus.NOT_FOUND, "fail", e.getMessage(), null);
    }
  }
}