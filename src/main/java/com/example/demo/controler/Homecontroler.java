package com.example.demo.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.repository.Userrepos;
import com.example.demo.service.Serviceimpl;
import com.example.demo.service.Userservice;
import com.example.demo.service.productservice;
import com.example.demo.service.service;

import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class Homecontroler {

    private final Serviceimpl serviceimpl;
    
    private Userrepos userrepos;
    
    @Autowired
    private Userservice userservice;
    
    @Autowired
	private productservice productserviceref;
    
	@Autowired
	private service serviceref;


    Homecontroler(Userrepos userrepos, Serviceimpl serviceimpl) {
        this.userrepos = userrepos;
        this.serviceimpl = serviceimpl;
    }
	
	@GetMapping("/registerform")
	public String showuser(Model model) {
		model.addAttribute("user", new User());
		return "Register";
	}

	@GetMapping("/login")
	public String userloginpage(Model model) {
		model.addAttribute("user", new User());
		return "Login";
	}
	
	   @PostMapping("/registered")
	    public String registerUser(@ModelAttribute User user, Model model) {

	        User existingUser = userrepos.findByEmail(user.getEmail());
	        if (existingUser != null) {
	            model.addAttribute("error", "Email already registered!");
	            return "Register";
	        }
	        user.setRole("USER");
	        userservice.createuser(user);
	        return "Login";
	    }
	   
	   @PostMapping("/loginsubmit")
	   public String loginsubmit(Model model) {
		   return "categories-crud";
	   }
	   
	   @GetMapping("/")
	   public String openhomepage(Model model) {
		   model.addAttribute("categories", serviceimpl.getallcategory());
		   
		   return "Homepage";
	   }
	   
	 // used for the user
	 @GetMapping("/productlist")
	 public String showproduct(Model model) {
		 model.addAttribute("productlist", productserviceref.getallproduct());
		 return "Showproducts";
	 }
	 
	 @GetMapping("/categorieslist")
	 public String showcategories( Model model) {
		 
		 model.addAttribute("categorylist",serviceref.getallcategory());
		 return "Homepage";
	 }
	 
	 @GetMapping("/productslist/{id}")
	 public String showcategoryproducts(Model model,@PathVariable Long id) {
		 
		 model.addAttribute("productlist",productserviceref.getallcategoryproducts(id));
		 return "Showproducts";
	 }
	 
}
