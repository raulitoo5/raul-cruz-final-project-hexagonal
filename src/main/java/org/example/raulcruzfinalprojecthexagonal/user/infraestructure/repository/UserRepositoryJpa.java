package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.repository;

import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryJpa extends JpaRepository<User, Integer> {
}

