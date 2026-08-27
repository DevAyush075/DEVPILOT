package com.example.backend.repository;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend.entity.User;


public interface UserRepository extends JpaRepository<User, UUID> {
    User findByGithubId(Long githubId);
    User findByGithubUsername(String githubUsername);
    User findByEmail(String email);
    
}
