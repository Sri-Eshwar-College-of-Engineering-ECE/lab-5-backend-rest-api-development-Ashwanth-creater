package com.project.usermanagementsystem.Repository;

import com.project.usermanagementsystem.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<UserEntity, Long> {
}