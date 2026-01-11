package com.leodev.cadastro_usuario.business;

import com.leodev.cadastro_usuario.infrastructure.entitys.Users;
import com.leodev.cadastro_usuario.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    // constructor method
    public UserService (UserRepository repository) {
        this.repository = repository;
    }

    // Save and close the connection w/ db
    public void userSave(Users user) {
        repository.saveAndFlush(user);
    }

    // find the user by email
    public Users findUserByEmail(String email) {

        // if the email is not found will show an exception msg
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not found!")
        );
    }

    public void deleteUserByEmail(String email) {
        repository.deleteByEmail(email);
    }

    public void updateUserById(Integer id, Users user) {
        Users userEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("User not found"));
        Users userUpdated = Users.builder()
                .email(user.getEmail() != null ? user.getEmail() :
                        userEntity.getEmail())
                .name(user.getName() != null ?
                        user.getName() : userEntity.getName())
                .id(userEntity.getId())
                .build();

        repository.saveAndFlush(userUpdated);
    }
}
