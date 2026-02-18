package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.repository.Cartrepos;
import com.example.demo.repository.Userrepos;

@Service
public class Cartserviceimpl implements Cartservice{
	
	@Autowired
	private Cartrepos cartreposref;
	
	public List<Cart> listofcart(){
		return cartreposref.findAll();
	}

	@Override
	public String deletecart(Long id) {
		cartreposref.deleteById(id);
		return "deleted";
	}

	@Override
	public Cart adddetails(Cart cart) {
		return cartreposref.save(cart);
	}

	@Override
	public List<Cart> getCurrentUserCartProducts(User user) {

	    if (user == null) {
	        throw new RuntimeException("User not found");
	    }

	    return cartreposref.findByUser(user);
	}

	@Override
	public double priceadition(User user) {
		
		List<Cart> cartItems = cartreposref.findByUser(user);
		double totalPrice = 0;
        for (Cart item : cartItems) {
            totalPrice += item.getProduct().getPrice() * item.getQuantity(); 
        }

		return totalPrice ;
	}




}
