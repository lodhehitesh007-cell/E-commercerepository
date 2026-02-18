package com.example.demo.controler;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.Categoryrepository;
import com.example.demo.repository.productrepos;
import com.example.demo.service.Serviceimpl;
import com.example.demo.service.productservice;
import com.example.demo.service.service;

@Controller
@RequestMapping("/admin")
public class Mycontroler {

	@Autowired
	private productrepos productrepos;
	
	@Autowired
    private final Categoryrepository categoryrepository;
	
    @Autowired
	private service serviceref;


    Mycontroler(Categoryrepository categoryrepository) {
        this.categoryrepository = categoryrepository;
    }
	

	@PostMapping("/categoryinsert")
	public Category addCategory(@RequestBody Category category ) {
		return serviceref.createcategory(category);
		
	}
	
	@GetMapping("/categorydetails")
	public List<Category> getcategorydetails() {
		return serviceref.getallcategory();
	}
	@GetMapping("/category/{id}")
	public void getcategory(@PathVariable int id) {
		 Category category =serviceref.getcategorydetail(id);
	}
	
    @PutMapping("/categoryupdate/{id}")
    public Category updatedetails(@PathVariable int id,  @RequestBody Category category) {
    	return serviceref.updatecategory(id, category);
    	
    }
    
    @DeleteMapping("/categorydelete/{id}")
    public String deletedetails( @PathVariable int  id) {
    	return serviceref.deletecategory(id) ; 
    }
    
    // logic for the admin to the crud on the categories 
    @GetMapping("/delete-category/{id}")
    public String deletecategoriespage(Model model,@PathVariable int id) {
    	serviceref.deletecategory(id);
    	
    	model.addAttribute("categorylist", serviceref.getallcategory());
    	return "categories-crud";
    }
	
    @GetMapping("/categories-crud")
    public String categoriesPage(Model model) {
    	model.addAttribute("categorylist", serviceref.getallcategory());
    	return "categories-crud";
    }
    
    @GetMapping("/Addnew-category")
    public String showAddCategory(Model model) {
        model.addAttribute("category", new Category());
        return "Addcategory";
    }
    
    @PostMapping("/save-category")
    public String saveaddCategory(@ModelAttribute Category category) {
    	serviceref.createcategory(category);
        return "redirect:/admin/categories-crud";
    }
    
	 @GetMapping("/Edit-category/{id}")
	 public String editcategory(Model model,@PathVariable int id) {
		 model.addAttribute("category", serviceref.getcategorydetail(id));
		 return "Addcategory";
	 }
	 
	 @PostMapping("/Edit-category/{id}")
	 public String saveeditcategory(@ModelAttribute Category category,@PathVariable int id) {
		 serviceref.createcategory(category);
		 return "redirect:/admin/categories-crud";
	 }
	
	 
	 
	 
	 
	 
	@Autowired
	private productservice productserviceref;
	
	
	@PostMapping("/productinsert")
	public Product addproduct(@RequestBody Product product) {
		return productserviceref.createproduct(product);
	}
	
	
	@GetMapping("/productdetails")
	public List<Product> getproductdetails(){
		return productserviceref.getallproduct();
	}
	
	@GetMapping("/product/{id}")
	public Product getproduct (@PathVariable long id ) {
		Product product = productserviceref.getproductdetail(id);
		return product;
	}

    
    @PostMapping("/productupdate/{id}")
    public String updateddetails(@PathVariable long id,@ModelAttribute Product product) {
    	productserviceref.updateproduct(id, product);
    	return "redirect:/admin/products-crud";
    }
 

    @DeleteMapping("/productdelete/{id}")
    public String deletedetailo( @PathVariable long id) {
    	return productserviceref.deleteproduct(id);   	
    }
    
     // crud operation on ui
    @GetMapping("/products-crud")
    public String productpage(Model model) {
    	model.addAttribute("productsList", productserviceref.getallproduct());
    	return "product-crud";
    }
    
    @GetMapping("/add-product")
    public String addnewproduct( Model model) {
    	model.addAttribute("categorylist",serviceref.getallcategory());
    	model.addAttribute("product", new Product());
    	return "Addproduct";
    }
    
    @PostMapping("/save-product")
    public String savenewproduct(@ModelAttribute Product product) {
    	productserviceref.createproduct(product);
    	return "redirect:/admin/products-crud" ;
    }
    
	 @GetMapping("/Edit-product/{id}")
	 public String editproduct(Model model,@PathVariable long id) {
		 model.addAttribute("product", productserviceref.getproductdetail(id));
		 model.addAttribute("categorylist",serviceref.getallcategory());
		 return "Addproduct";
	 }
	 
	 
	 @GetMapping("/delete-product/{id}")
	    public String deleteproductpage(Model model,@PathVariable long id) {
		 productserviceref.deleteproduct(id);
	    	
	    	model.addAttribute("productsList", productserviceref.getallproduct());
	    	return "product-crud";
	    }
	 

	 @GetMapping("/dashboard")
	    public String showDashboard(Model model) {

	        // Count products
	        long totalProducts = productrepos.count();

	        // Count categories
	        long totalCategories = categoryrepository.count();

	        // Send data to Thymeleaf
	        model.addAttribute("totalProducts", totalProducts);
	        model.addAttribute("totalCategories", totalCategories);

	        // For active sidebar link
	        model.addAttribute("activePage", "dashboard");

	        return "Dashboard"; 
	    }
    
       
}
