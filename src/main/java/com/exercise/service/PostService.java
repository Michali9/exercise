package com.exercise.service;

import com.exercise.dto.CreatePostRequest;
import com.exercise.dto.PostDTO;
import com.exercise.exception.ResourceNotFoundException;
import com.exercise.model.Post;
import com.exercise.model.User;
import com.exercise.repository.PostRepository;
import com.exercise.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository,
                       UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PostDTO createPost(CreatePostRequest request) {
        User author = userRepository.findById(request.getAuthorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Author not found with id: " + request.getAuthorId()));

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(author);

        Post savedPost = postRepository.save(post);
        return toPostDTO(savedPost);
    }

    @Transactional(readOnly = true)
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(this::toPostDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PostDTO getPostById(Long id) {
        return postRepository.findById(id)
                .map(this::toPostDTO)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Post not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<PostDTO> getPostsByAuthorId(Long authorId) {
        return postRepository.findByAuthorId(authorId)
                .stream()
                .map(this::toPostDTO)
                .collect(Collectors.toList());
    }

    // Mapper
    private PostDTO toPostDTO(Post post) {
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setAuthorId(post.getAuthor().getId());
        dto.setAuthorFirstName(post.getAuthor().getFirstName());
        dto.setAuthorLastName(post.getAuthor().getLastName());
        return dto;
    }
}
