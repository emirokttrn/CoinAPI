package com.emir.criptoapi.repository;

import com.emir.criptoapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {
  Boolean findByName(String name);
}
