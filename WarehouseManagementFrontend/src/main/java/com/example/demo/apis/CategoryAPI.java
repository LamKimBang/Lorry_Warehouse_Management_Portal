package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.Categories;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface CategoryAPI {
	
	@POST("categories/create")
	public Call<Void> create(@Body Categories category);

	@PUT("categories/update")
	public Call<Void> update(@Body Categories category);

	@DELETE("categories/delete/{id}")
	public Call<Void> delete(@Path("id") Long id);

	@GET("categories/find-all")
	public Call<List<Categories>> findAll();

	@GET("categories/find-by-id/{id}")
	public Call<Categories> findById(@Path("id") Long id);

	@GET("categories/find-by-company-id/{companyId}")
	public Call<List<Categories>> findByCompanyId(@Path("companyId") Long companyId);

}
