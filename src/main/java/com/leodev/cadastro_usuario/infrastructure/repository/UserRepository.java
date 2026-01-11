package com.leodev.cadastro_usuario.infrastructure.repository;

import com.leodev.cadastro_usuario.infrastructure.entitys.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Integer> {

    Optional<Users> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
