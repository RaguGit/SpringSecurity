package com.JWTAuthentication.JWTAuthentication.service;

import com.JWTAuthentication.JWTAuthentication.model.AuthenticatedUserModel;
import com.JWTAuthentication.JWTAuthentication.model.User;
import com.JWTAuthentication.JWTAuthentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         User user=userRepository.findByUserName(username).get();
         System.out.println("**username is**"+user.getUserName());
         return new AuthenticatedUserModel(user);
    }
}
