package com.RepoLens.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.RepoLens.backend.Entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepo extends JpaRepository<User, UUID>{
    Optional<User> findByGithubId(Long githubId);
}