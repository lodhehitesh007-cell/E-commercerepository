package com.example.demo.controler;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CustomUserDetails;
import com.example.demo.model.Cart;
import com.example.demo.model.CustomUserDetail;
import com.example.demo.model.User;
import com.example.demo.repository.Cartrepos;
import com.example.demo.repository.Userrepos;
import com.example.demo.service.Cartservice;
import com.example.demo.service.Userservice;
import com.example.demo.service.Userserviceimpl;
import com.example.demo.service.productservice;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;

@Controller
@RequestMapping("/users")
public class Usercontroler {
	@Autowired
	private Userservice userservice;
	
	@Autowired
	private productservice productserviceref;
	
	@Autowired 
	private Cartservice cartservice;
	
	@Autowired
	private Cartrepos cartreposref;
	
	
	@PostMapping("/insertuser")
	public ResponseEntity<?> insertuser(@RequestBody User user) {
		
		return ResponseEntity.ok(userservice.createuser(user));
	}
	
	@GetMapping
	public List<User> userdetails(){
		return userservice.getalluser();
	} 
	
	@GetMapping("/user/{id}")
	public User getuser(@PathVariable int id) {
		return userservice.getuserdetail(id) ;
	}
	
	@DeleteMapping("/deleteuser/{id}")
	public String deleteuser(  @PathVariable int id) {
		return userservice.deleteuser(id);
	}
	
	// shpoing logic for the user add to cart 
		 
    @PostMapping("/addtocart")
    public String Addtocart(@ModelAttribute Cart cart,Model model, Principal principal) {
    	User currentUser = userservice.findByEmail(principal.getName());
    	cart.setUser(currentUser);
    	cartservice.adddetails(cart);
    	model.addAttribute("cartitems", cartservice.getCurrentUserCartProducts(currentUser));
    	model.addAttribute("totalPrice", cartservice.priceadition(currentUser));
    	return "cart";
    }
    
    @GetMapping("/deletecarts/{id}")
    public String deletecarts(Model model, Principal principal, @PathVariable long id) {
    	User currentUser = userservice.findByEmail(principal.getName());
    	cartservice.deletecart(id);
    	 model.addAttribute("cartitems", cartservice.getCurrentUserCartProducts(currentUser)); 
    	 model.addAttribute("totalPrice", cartservice.priceadition(currentUser));
    	return "cart";
    }
    
    
    
    @GetMapping("/my-cart")
    public String  getMyCart(Principal principal, Model model) {
        User currentUser = userservice.findByEmail(principal.getName());
    	 model.addAttribute("cartitems", cartservice.getCurrentUserCartProducts(currentUser)); 
    	 model.addAttribute("totalPrice", cartservice.priceadition(currentUser));
    	return "cart";
        
    }
      
    @GetMapping("/checkout")
    public String take() {
    	return "Checkout";
    }
  
}
