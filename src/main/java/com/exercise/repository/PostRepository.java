package com.exercise.repository;

import com.exercise.model.Post;
import com.exercise.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Find all posts by a specific author (User)
    List<Post> findByAuthor(User author);

    // Find all posts by the author's ID
    List<Post> findByAuthorId(Long userId);

    // Find all posts where the title contains a string (case-insensitive)
    List<Post> findByTitleContainingIgnoreCase(String keyword);
    @Query("SELECT p FROM Post p JOIN p.author u WHERE u.lastName = :lastName")
    List<Post> findPostsByAuthorLastName (@Param("lastName") String lastName);

    List<Post> findByAuthorLastName(String lastName);


}
