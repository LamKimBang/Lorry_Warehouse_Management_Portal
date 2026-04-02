package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.ProductAPI;
import com.example.demo.apis.UserAPI;
import com.example.demo.entities.LoginRequest;
import com.example.demo.entities.LoginResult;
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;

import retrofit2.Response;

@Service
public class UserServiceImpl implements UserService {
	
	@Override
	public Users findById(Long id) {
		try {
			UserAPI userAPI = APIClient.getClient().create(UserAPI.class);
			Response<Users> response = userAPI.findById(id).execute();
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
	public Users findByUsername(String username) {
		try {
			UserAPI userAPI = APIClient.getClient().create(UserAPI.class);
			Response<Users> response = userAPI.findByUsername(username).execute();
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
	public LoginResult login(String username, String password) {
		try {
			UserAPI userAPI = APIClient.getClient().create(UserAPI.class);
			Response<LoginResult> response = userAPI.login(new LoginRequest(username, password)).execute();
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
	public void logout() {
	    try {
	    	UserAPI userAPI = APIClient.getClient().create(UserAPI.class);
	        userAPI.logout().execute();
	    } catch (Exception e) {
			e.printStackTrace();
	    }
	}

}
