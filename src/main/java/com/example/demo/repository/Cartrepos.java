package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Cart;
import com.example.demo.model.User;

public interface Cartrepos extends JpaRepository<Cart, Long> {
	List<Cart> findByUser(User user);
}
