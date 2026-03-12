package com.example.webbanhang0602.repository;

import com.example.webbanhang0602.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<User, String>
{
    Optional<User> findByUsername(String username);
}
