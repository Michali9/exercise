package com.exercise.controller;

import com.exercise.dto.CreatePostRequest;
import com.exercise.dto.PostDTO;
import com.exercise.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // POST /api/posts
    @PostMapping
    public ResponseEntity<PostDTO> createPost(@RequestBody CreatePostRequest request) {
        PostDTO newPost = postService.createPost(request);
        return new ResponseEntity<>(newPost, HttpStatus.CREATED);
    }

    // GET /api/posts
    @GetMapping
    public List<PostDTO> getAllPosts() {
        return postService.getAllPosts();
    }

    // GET /api/posts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable Long id) {
        PostDTO post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    // GET /api/posts/by-author?authorId=1
    @GetMapping("/by-author")
    public List<PostDTO> getPostsByAuthor(@RequestParam Long authorId) {
        return postService.getPostsByAuthorId(authorId);
    }
}

