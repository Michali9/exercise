package com.exercise;

import com.exercise.model.Post;
import com.exercise.model.User;
import com.exercise.repository.PostRepository;
import com.exercise.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public DataInitializer(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // אופציונלי: לנקות נתונים קודמים כדי שלא יהיו כפילויות בכל ריצה
        postRepository.deleteAll();
        userRepository.deleteAll();

        System.out.println("--- STARTING DATA INITIALIZATION ---");

        // יצירת משתמשים
        User user1 = new User("Jane", "Doe", "jane.doe@example.com");
        User user2 = new User("John", "Smith", "john.smith@example.com");
        User user3 = new User("John", "Doe", "john.doe@example.com");

        // שמירת משתמשים
        userRepository.saveAll(List.of(user1, user2, user3));

        // יצירת פוסטים (מקושרים למשתמשים)
        Post post1 = new Post("Spring Data JPA", "This is a post about JPA.", user1);
        Post post2 = new Post("Hibernate", "This is a post about Hibernate.", user1);
        Post post3 = new Post("JPQL", "This is a post about JPQL.", user2);

        // שימוש בהלפרים כדי לשמור סנכרון דו-צדדי
        user1.addPost(post1);
        user1.addPost(post2);
        user2.addPost(post3);

        // שמירת משתמשים שוב תגרום (בזכות cascade) לשמירת הפוסטים
        userRepository.saveAll(List.of(user1, user2));

        System.out.println("--- DATA INITIALIZATION COMPLETE ---");

        // --- בדיקת שאילתות נגזרות (Derived Queries) ---

        System.out.println("\n--- TESTING DERIVED QUERIES ON USERS ---");
        List<User> does = userRepository.findByLastNameOrderByFirstNameAsc("Doe");
        System.out.println("Users with last name 'Doe' (ordered by first name):");
        does.forEach(u ->
                System.out.println("\t" + u.getFirstName() + " " + u.getLastName())
        );

        System.out.println("\n--- TESTING DERIVED QUERIES ON POSTS ---");
        // כאן נשתמש במתודה שנגדיר ב-PostRepository:
        List<Post> postsByDoe = postRepository.findByAuthorLastName("Doe");
        System.out.println("Posts by authors with last name 'Doe':");
        postsByDoe.forEach(p ->
                System.out.println("\t" + p.getTitle() + " by " + p.getAuthor().getFirstName())
        );
    }
}
