package com.JWTAuthentication.JWTAuthentication.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="User_model")
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String userName;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    
}
