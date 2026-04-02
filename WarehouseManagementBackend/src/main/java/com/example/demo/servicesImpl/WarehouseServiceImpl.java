package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.CategoriesInsertDTO;
import com.example.demo.dtos.WarehousesDTO;
import com.example.demo.dtos.WarehousesInsertDTO;
import com.example.demo.entities.Categories;
import com.example.demo.entities.Warehouses;
import com.example.demo.repositories.WarehouseRepository;
import com.example.demo.services.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {
	
	@Autowired
	private WarehouseRepository warehouseRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(WarehousesInsertDTO warehouseInsertDTO) {
		try {
			Warehouses warehouse = modelMapper.map(warehouseInsertDTO, Warehouses.class);
			warehouseRepository.save(warehouse);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(WarehousesDTO warehouseDTO) {
		try {
			Warehouses warehouse = modelMapper.map(warehouseDTO, Warehouses.class);
			warehouseRepository.save(warehouse);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(Long id) {
		try {
			warehouseRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<WarehousesDTO> findAll() {
		List<Warehouses> warehouses = warehouseRepository.findAll();
		return modelMapper.map(warehouses, new TypeToken<List<WarehousesDTO>>() {}.getType());
	}

	@Override
	public WarehousesDTO findById(Long id) {
		Warehouses warehouse = warehouseRepository.findById(id).get();
		return modelMapper.map(warehouse, WarehousesDTO.class);
	}

	@Override
	public List<WarehousesDTO> findByCompanyId(Long companyId) {
		List<Warehouses> categories = warehouseRepository.findByCompanyId(companyId);
		return modelMapper.map(categories, new TypeToken<List<WarehousesDTO>>() {}.getType());
	}

}
