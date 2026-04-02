package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;

public interface InventoryService {
	
	public boolean create(Inventories inventory);

	public boolean update(Inventories inventory);

	public boolean delete(Long id);

	public Inventories findById(Long id);

	public Inventories findByProductIdAndWarehouseId(Long productId, Long warehouseId);

	public List<Inventories> findByCompanyId(Long companyId);

}
