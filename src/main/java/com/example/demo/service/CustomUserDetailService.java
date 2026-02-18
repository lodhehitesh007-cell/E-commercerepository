package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.Userrepos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@Primary

public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private Userrepos userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email);

        if(user == null) {
			throw new UsernameNotFoundException("User not found");
		}
		
		return new CustomUserDetail(user);
//        String roleWithPrefix = "ROLE_" + user.getRole().toUpperCase();
//
//        return new org.springframework.security.core.userdetails.User(
//                user.getEmail(),
//                user.getPassword(),
//                Collections.singletonList(new SimpleGrantedAuthority(roleWithPrefix))
//        );
    }
}
