package com.JWTAuthentication.JWTAuthentication.request;

import com.JWTAuthentication.JWTAuthentication.model.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class UserRequest {
    private String userName;
    private String password;
    private String role;
}
