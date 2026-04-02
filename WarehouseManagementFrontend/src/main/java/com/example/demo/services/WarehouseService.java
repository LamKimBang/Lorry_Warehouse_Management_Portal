package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.Categories;
import com.example.demo.entities.Warehouses;

public interface WarehouseService {

	public boolean create(Warehouses warehouse);

	public boolean update(Warehouses warehouse);

	public boolean delete(Long id);
	
	public List<Warehouses> findAll();

	public Warehouses findById(Long id);

	public List<Warehouses> findByCompanyId(Long companyId);

}
