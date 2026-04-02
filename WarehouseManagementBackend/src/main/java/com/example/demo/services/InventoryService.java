package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.InventoriesDTO;
import com.example.demo.dtos.InventoriesInsertDTO;

public interface InventoryService {

	public boolean create(InventoriesInsertDTO inventoriesInsertDTO);
	
	public boolean update(InventoriesDTO inventoriesDTO);

	public boolean delete(Long id);

	public InventoriesDTO findById(Long id);
	
	public InventoriesDTO findByProductIdAndWarehouseId(Long productId, Long warehouseId);

	public List<InventoriesDTO> findByCompanyId(Long companyId);

}
