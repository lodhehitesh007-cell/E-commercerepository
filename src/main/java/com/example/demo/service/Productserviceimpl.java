package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.*;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
@Service
public class Productserviceimpl implements productservice{
	
	@Autowired
	private productrepos productrepos;
	
	@Autowired
	private Categoryrepository categoryrepos;

	public Product createproduct(Product product) {
		return productrepos.save(product);
	}
	
	@Override
	public List<Product> getallproduct() {
		return productrepos.findAll();
	}

	@Override
	public Product getproductdetail(long id) {
		return  productrepos.findById(id).orElse(null);
	}

	@Override
	public Product updateproduct(long id,Product product) {
//		Product product1= productrepos.findById(product.getProduct_id()).orElseThrow();
		Product product1= productrepos.findById(id).orElseThrow();

	    product1.setName(product.getName());
	    product1.setPrice(product.getPrice());
	    product1.setWeight(product.getWeight());
	    product1.setImgName(product.getImgName());
	    
	    if(product.getCategory() != null) {
	    	Category cat = categoryrepos.findById(product.getCategory().getId()).orElseThrow();
	    	
	    	product1.setCategory(cat);
	    }
	    
		return productrepos.save(product1);
	}

	@Override
	public String deleteproduct(long id) {
		productrepos.deleteById(id);
		return "successfully deleted";
	}
	
	@Override
	public List<Product> getallcategoryproducts(Long id) {
		return productrepos.findAllByCategoryId(id);
	}

}
