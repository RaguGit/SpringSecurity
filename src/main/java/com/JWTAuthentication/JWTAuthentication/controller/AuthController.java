package com.JWTAuthentication.JWTAuthentication.controller;

import com.JWTAuthentication.JWTAuthentication.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.JWTAuthentication.JWTAuthentication.request.AuthRequest;

@RestController
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;  //this instance is used to call autenticate method which will object of type Authenticate

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequest authRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));
            return jwtUtil.generateToken(authRequest.getUserName());

        } catch (Exception e) {
            throw e;
        }
    }
}
