package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.WarehousesDTO;
import com.example.demo.dtos.WarehousesInsertDTO;

public interface WarehouseService {
	
	public boolean create(WarehousesInsertDTO warehouseInsertDTO);
	
	public boolean update(WarehousesDTO warehouseDTO);

	public boolean delete(Long id);
	
	public List<WarehousesDTO> findAll();
	
	public WarehousesDTO findById(Long id);

	public List<WarehousesDTO> findByCompanyId(Long companyId);

}
