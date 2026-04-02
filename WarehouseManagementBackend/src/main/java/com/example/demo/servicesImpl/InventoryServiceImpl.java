package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.InventoriesDTO;
import com.example.demo.dtos.InventoriesInsertDTO;
import com.example.demo.dtos.ProductsDTO;
import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;
import com.example.demo.repositories.InventoryRepository;
import com.example.demo.services.InventoryService;

@Service
public class InventoryServiceImpl implements InventoryService {
	
	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(InventoriesInsertDTO inventoriesInsertDTO) {
		try {
			Inventories inventory = modelMapper.map(inventoriesInsertDTO, Inventories.class);
			inventoryRepository.save(inventory);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(InventoriesDTO inventoriesDTO) {
		try {
			Inventories inventory = modelMapper.map(inventoriesDTO, Inventories.class);
			inventoryRepository.save(inventory);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(Long id) {
		try {
			inventoryRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public InventoriesDTO findById(Long id) {
		Inventories inventories = inventoryRepository.findById(id).get();
		return modelMapper.map(inventories, InventoriesDTO.class);
	}

	@Override
	public InventoriesDTO findByProductIdAndWarehouseId(Long productId, Long warehouseId) {
		Inventories inventory = inventoryRepository.findByProductIdAndWarehouseId(productId, warehouseId);
		return modelMapper.map(inventory, InventoriesDTO.class);
	}

	@Override
	public List<InventoriesDTO> findByCompanyId(Long companyId) {
		List<Inventories> inventories = inventoryRepository.findByCompanyId(companyId);
		return modelMapper.map(inventories, new TypeToken<List<InventoriesDTO>>() {}.getType());
	}

}
