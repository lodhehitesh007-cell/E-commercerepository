package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.Categoryrepository;

@Service
public class Serviceimpl  implements service{
	
	@Autowired
	private Categoryrepository categoryrepos;

	@Override
	public Category createcategory(Category obj) {
		return categoryrepos.save(obj);
	}

	@Override
	public List<Category> getallcategory() {
		
		return categoryrepos.findAll();
	}

	@Override
	public Category getcategorydetail(int id) {		
		return categoryrepos.findById(id).orElse(null);
	}

	@Override
	public Category updatecategory(int id, Category category) {
		Category category2= categoryrepos.findById(id).orElse(null);
		category2.setName(category.getName());
		return categoryrepos.save(category2);
	}

	@Override
	public String deletecategory(int id) {
	    categoryrepos.deleteById(id);
		return "Successfully deleted";
	}

	

}
