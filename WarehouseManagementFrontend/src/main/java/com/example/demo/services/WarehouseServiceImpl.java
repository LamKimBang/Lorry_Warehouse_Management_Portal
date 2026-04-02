package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.WarehouseAPI;
import com.example.demo.entities.Warehouses;

import retrofit2.Response;

@Service
public class WarehouseServiceImpl implements WarehouseService {
	
	@Override
	public boolean create(Warehouses warehouse) {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<Void> response = warehouseAPI.create(warehouse).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Warehouses warehouse) {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<Void> response = warehouseAPI.update(warehouse).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}


	@Override
	public boolean delete(Long id) {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<Void> response = warehouseAPI.delete(id).execute();
			return response.isSuccessful();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Warehouses> findAll() {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<List<Warehouses>> response = warehouseAPI.findAll().execute();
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

	@Override
	public Warehouses findById(Long id) {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<Warehouses> response = warehouseAPI.findById(id).execute();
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
	public List<Warehouses> findByCompanyId(Long companyId) {
		try {
			WarehouseAPI warehouseAPI = APIClient.getClient().create(WarehouseAPI.class);
			Response<List<Warehouses>> response = warehouseAPI.findByCompanyId(companyId).execute();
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
