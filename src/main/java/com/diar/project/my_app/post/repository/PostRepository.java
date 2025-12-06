package com.diar.project.my_app.post.repository;

import com.diar.project.my_app.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}