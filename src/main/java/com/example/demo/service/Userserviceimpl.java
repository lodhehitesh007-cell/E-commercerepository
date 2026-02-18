package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Category;
import com.example.demo.model.User;
import com.example.demo.repository.Userrepos;
@Service
public class Userserviceimpl implements Userservice{
	
	@Autowired
	private Userrepos userreposref;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	

	@Override
	public User createuser(User user) {
		 User user2 = new User(user.getFullName(), user.getEmail(), passwordEncoder.encode(user.getPassword()),user.getRole());
		 return userreposref.save(user2);
	}

	@Override
	public List<User> getalluser() {
		return userreposref.findAll() ;
	}

	@Override
	public User getuserdetail(@PathVariable  long id) {
		 User user = userreposref.findById(id).orElse(null);
		 if(user!=null) {
			 return user; 
		 }
		 else {
			 return null;
		 }
	}

	@Override
	public String deleteuser( @PathVariable long id) {
	    userreposref.deleteById(id);
		return "deleted successfully" ;
	}

	
	@Override
	public User findByEmail(String email) {
		return userreposref.findByEmail(email);
	}
}
	

