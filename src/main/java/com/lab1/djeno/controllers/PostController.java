package com.lab1.djeno.controllers;

import com.lab1.djeno.DTOs.PostCreateRequest;

import com.lab1.djeno.DTOs.PostResponse;
import com.lab1.djeno.models.Post;
import com.lab1.djeno.models.User;
import com.lab1.djeno.repositories.PostRepository;
import com.lab1.djeno.repositories.UserRepository;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostController(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }
    @GetMapping
    public List<PostResponse> getData() {
        return postRepository.findAll().stream().map(PostResponse::from).toList();
    }
    @PostMapping
    public PostResponse create(@Valid @RequestBody PostCreateRequest req, Authentication auth) {
        var user = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));

        Post post = new Post();
        post.setTitle(req.getTitle());
        post.setContent(req.getContent());
        post.setCreatedAt(Instant.now());
        post.setAuthor(user);
        post.setAuthorUsername(user.getUsername());

        return PostResponse.from(postRepository.save(post));
    }
}
