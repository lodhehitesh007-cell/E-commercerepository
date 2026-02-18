package com.example.demo.service;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Set;

@Service
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
//        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

    	var authorities = authentication.getAuthorities();
		
		var roles = authorities.stream().map(r -> r.getAuthority()).findFirst();
		if(roles.orElse("").equals("ADMIN")) {
			response.sendRedirect("/admin/categories-crud");
		} else if(roles.orElse("").equals("USER")) {
			response.sendRedirect("/");
		} else {
			response.sendRedirect("/error");
		}
//        if (roles.contains("ADMIN")) {
//            response.sendRedirect("/admin/categories-crud");
//        } else if (roles.contains("USER")) {
//            response.sendRedirect("/shop");
//        } else {
//            response.sendRedirect("/error");
//        }
    }
}