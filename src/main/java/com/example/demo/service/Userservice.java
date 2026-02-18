package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.User;

public interface Userservice {
	public User createuser(User user);
	public List<User> getalluser();
	public User getuserdetail(long id);
	public String deleteuser(long id);
	public User findByEmail(String email);
}
