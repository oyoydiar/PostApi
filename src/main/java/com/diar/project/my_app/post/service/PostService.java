package com.diar.project.my_app.post.service;

import com.diar.project.my_app.model.Post;
import com.diar.project.my_app.model.User;
import com.diar.project.my_app.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

  private final PostRepository postRepository;

  public List<Post> findAll() {
    return postRepository.findAll();
  }

  public Post findById(Long id) {
    return postRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Post tidak ditemukan dengan ID: " + id));
  }

  @Transactional
  public Post createPost(Post post, User author) {
    post.setAuthor(author);
    return postRepository.save(post);
  }

  @Transactional
  public Post updatePost(Long id, Post postDetails, User user) {
    Post post = findById(id);

    if (!post.getAuthor().getId().equals(user.getId())) {
      throw new SecurityException("Anda tidak diizinkan untuk mengedit post ini.");
    }

    post.setContent(postDetails.getContent());

    return postRepository.save(post);
  }

  @Transactional
  public void deletePost(Long id, User user) {
    Post post = findById(id);

    if (!post.getAuthor().getId().equals(user.getId())) {
      throw new SecurityException("Anda tidak diizinkan untuk menghapus post ini.");
    }

    postRepository.delete(post);
  }
}