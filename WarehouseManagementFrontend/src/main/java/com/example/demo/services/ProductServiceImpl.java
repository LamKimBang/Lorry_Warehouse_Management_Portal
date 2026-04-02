package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.ProductAPI;
import com.example.demo.entities.Products;

import retrofit2.Response;

@Service
public class ProductServiceImpl implements ProductService {

	@Override
	public boolean create(Products product) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<Void> response = productAPI.create(product).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Products product) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<Void> response = productAPI.update(product).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(Long id) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<Void> response = productAPI.delete(id).execute();
			return response.isSuccessful();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Products> findAll() {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<List<Products>> response = productAPI.findAll().execute();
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
	public List<Products> filter(Products product) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<List<Products>> response = productAPI.filter(product).execute();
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
	public Products findById(Long id) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<Products> response = productAPI.findById(id).execute();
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
	public List<Products> findByCompanyId(Long companyId) {
		try {
			ProductAPI productAPI = APIClient.getClient().create(ProductAPI.class);
			Response<List<Products>> response = productAPI.findByCompanyId(companyId).execute();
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
