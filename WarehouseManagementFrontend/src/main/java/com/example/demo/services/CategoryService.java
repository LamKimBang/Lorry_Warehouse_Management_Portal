package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.Categories;

public interface CategoryService {
	
	public boolean create(Categories category);

	public boolean update(Categories category);

	public boolean delete(Long id);
	
	public List<Categories> findAll();

	public Categories findById(Long id);

	public List<Categories> findByCompanyId(Long companyId);

}
