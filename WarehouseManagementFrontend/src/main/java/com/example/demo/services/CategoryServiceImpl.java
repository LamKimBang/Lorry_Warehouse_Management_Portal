package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.CategoryAPI;
import com.example.demo.entities.Categories;

import retrofit2.Response;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Override
	public boolean create(Categories category) {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<Void> response = categoryAPI.create(category).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean update(Categories category) {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<Void> response = categoryAPI.update(category).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}


	@Override
	public boolean delete(Long id) {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<Void> response = categoryAPI.delete(id).execute();
			return response.isSuccessful();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<Categories> findAll() {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<List<Categories>> response = categoryAPI.findAll().execute();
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
	public Categories findById(Long id) {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<Categories> response = categoryAPI.findById(id).execute();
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
	public List<Categories> findByCompanyId(Long companyId) {
		try {
			CategoryAPI categoryAPI = APIClient.getClient().create(CategoryAPI.class);
			Response<List<Categories>> response = categoryAPI.findByCompanyId(companyId).execute();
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
