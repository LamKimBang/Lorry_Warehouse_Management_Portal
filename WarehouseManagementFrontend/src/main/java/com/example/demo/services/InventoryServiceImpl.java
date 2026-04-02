package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.InventoryAPI;
import com.example.demo.entities.Inventories;

import retrofit2.Response;

@Service
public class InventoryServiceImpl implements InventoryService {

	@Override
	public boolean create(Inventories inventory) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<Void> response = inventoryAPI.create(inventory).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Inventories inventory) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<Void> response = inventoryAPI.update(inventory).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}


	@Override
	public boolean delete(Long id) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<Void> response = inventoryAPI.delete(id).execute();
			return response.isSuccessful();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Inventories findById(Long id) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<Inventories> response = inventoryAPI.findById(id).execute();
			if(response.isSuccessful()) {
				return response.body();
			} else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Inventories findByProductIdAndWarehouseId(Long productId, Long warehouseId) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<Inventories> response = inventoryAPI.findByProductIdAndWarehouseId(productId, warehouseId).execute();
			if(response.isSuccessful()) {
				return response.body();
			} else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Inventories> findByCompanyId(Long companyId) {
		try {
			InventoryAPI inventoryAPI = APIClient.getClient().create(InventoryAPI.class);
			Response<List<Inventories>> response = inventoryAPI.findByCompanyId(companyId).execute();
			if(response.isSuccessful()) {
				return response.body();
			} else {
				return null;
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
