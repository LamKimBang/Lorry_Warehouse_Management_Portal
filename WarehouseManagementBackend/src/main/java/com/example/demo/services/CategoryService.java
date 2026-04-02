package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.CategoriesInsertDTO;

public interface CategoryService {
	
	public boolean create(CategoriesInsertDTO categoryInsertDTO);
	
	public boolean update(CategoriesDTO categoryDTO);

	public boolean delete(Long id);
	
	public List<CategoriesDTO> findAll();
	
	public CategoriesDTO findById(Long id);

	public List<CategoriesDTO> findByCompanyId(Long companyId);

}
