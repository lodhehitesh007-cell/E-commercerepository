package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Cart;
import com.example.demo.model.User;


public interface Cartservice {
 public List<Cart> listofcart();
 public String deletecart(Long id); 
 public Cart adddetails(Cart cart);
 public List<Cart> getCurrentUserCartProducts(User user);
 public double priceadition( User user);
}
