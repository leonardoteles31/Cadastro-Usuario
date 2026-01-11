package com.leodev.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="user")
@Entity

public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) //  Generates an ID automatically
    private Integer id;


    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "name")
    private String name;


}
