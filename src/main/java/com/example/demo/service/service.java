package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.Category;

public interface service {
	public Category createcategory(Category obj);
	public List<Category> getallcategory(); 
	public Category getcategorydetail(int id);
	public Category updatecategory(int id ,Category category);
    public String deletecategory(int id);
}
