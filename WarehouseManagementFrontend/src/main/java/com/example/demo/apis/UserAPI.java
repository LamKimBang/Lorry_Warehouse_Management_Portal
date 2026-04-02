package com.example.demo.apis;

import com.example.demo.entities.LoginRequest;
import com.example.demo.entities.LoginResult;
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface UserAPI {

	@GET("users/find-by-id/{id}")
	public Call<Users> findById(@Path("id") Long id);

	@GET("users/find-by-username/{username}")
	public Call<Users> findByUsername(@Path("username") String username);
	
	@POST("users/login")
	public Call<LoginResult> login(@Body LoginRequest request);

	@POST("users/logout")
	public Call<Void> logout();

}
