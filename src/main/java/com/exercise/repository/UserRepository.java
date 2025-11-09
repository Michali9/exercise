package com.exercise.repository;

import com.exercise.dto.UserEmail;
import com.exercise.model.User;

import jakarta.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
 import org. springframework .data.jpa. repository .Query;
 import org. springframework .data. repository .query.Param;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);

    // SELECT * FROM users WHERE last_name = ? ORDER BY first_name ASC
    List<User> findByLastNameOrderByFirstNameAsc(String lastName);

    // SELECT * FROM users WHERE first_name = ? AND last_name = ?
    Optional<User> findByFirstNameAndLastName(String firstName, String lastName);
     // ... imports ...

    @Query("SELECT u FROM User u WHERE u.email = ?1")
    Optional<User> findUserByEmailAddress (String email);

 //
    @Query("SELECT u FROM User u WHERE u.lastName = :lastName")
    List<User> findUsersByLastName (@Param("lastName") String lastName );

    @Query("SELECT new com.example.demo.dto.UserEmail(u.firstName , u.email) FROM User uWHERE u.lastName = :lastName")
    List<UserEmail> findUserEmailsByLastName (@Param("lastName") String lastName );

    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.email = :newEmail WHERE u.id = :userId")
    int updateUserEmail (@Param("userId") Long userId , @Param("newEmail") String newEmail );

}
