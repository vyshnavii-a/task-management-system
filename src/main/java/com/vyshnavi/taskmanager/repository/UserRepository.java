package com.vyshnavi.taskmanager.repository;

import com.vyshnavi.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}