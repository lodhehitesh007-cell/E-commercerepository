package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Category;
import com.example.demo.model.Product;

public interface productservice {
	public Product createproduct(Product product); 
	public List<Product> getallproduct();
	public Product getproductdetail(long id);
	public Product updateproduct(long id ,Product product);
	public String deleteproduct(long id);
	public List<Product> getallcategoryproducts(Long id);
}
