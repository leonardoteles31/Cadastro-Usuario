package com.leodev.cadastro_usuario.controller;

import com.leodev.cadastro_usuario.business.UserService;
import com.leodev.cadastro_usuario.infrastructure.entitys.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping // record datas
    public ResponseEntity<Void> userSave(@RequestBody Users user) {
        userService.userSave(user);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Users> findUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(userService.findUserByEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteUserByEmail(@RequestParam String email) {
        userService.deleteUserByEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateUserById(@RequestParam Integer id,
                                               @RequestBody Users user) {
        userService.updateUserById(id, user);
        return ResponseEntity.ok().build();
    }
}
