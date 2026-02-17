package com.lab1.djeno.repositories;

import com.lab1.djeno.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
