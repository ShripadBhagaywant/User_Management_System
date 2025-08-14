package com.shripad.UserManagementApp.Repository;

import com.shripad.UserManagementApp.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String name);
}
