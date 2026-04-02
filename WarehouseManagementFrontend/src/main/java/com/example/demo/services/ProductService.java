package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.Products;

public interface ProductService {

	public boolean create(Products product);

	public boolean update(Products product);

	public boolean delete(Long id);
	
	public List<Products> findAll();

	public List<Products> filter(Products product);

	public Products findById(Long id);

	public List<Products> findByCompanyId(Long companyId);

}
