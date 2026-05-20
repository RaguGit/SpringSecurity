package com.JWTAuthentication.JWTAuthentication.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthenticatedUserModel implements UserDetails{
	
	private User user;
	private List<GrantedAuthority> authorities;
	public AuthenticatedUserModel(User user) {
        Set<SimpleGrantedAuthority> authorities=new HashSet<>();
		this.user=user;
//        this.authorities = List.of(user.getRole())
//                .stream()
//                .map(SimpleGrantedAuthority::new)
//                .collect(Collectors.toList());
        this.authorities=getAuthorities().stream().collect(Collectors.toList());
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
      Set<SimpleGrantedAuthority> authorities=new HashSet<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_"+user.getRole().name()));
        Set<SimpleGrantedAuthority> permissionAuthorites=user.getRole().getPermissions().stream().
                                                           map(permissions -> new SimpleGrantedAuthority(permissions.name()) ).collect(Collectors.toSet());
        authorities.addAll(permissionAuthorites);
		return authorities;
	}

	@Override
	public String getPassword() {
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getUserName();
	}

}
