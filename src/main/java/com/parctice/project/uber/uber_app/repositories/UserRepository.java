package com.parctice.project.uber.uber_app.repositories;

import com.parctice.project.uber.uber_app.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    User findByUsername(String username);

    Optional<User> findByEmail(String email);
}
