package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.Warehouses;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface WarehouseAPI {

	@POST("warehouses/create")
	public Call<Void> create(@Body Warehouses warehouse);

	@PUT("warehouses/update")
	public Call<Void> update(@Body Warehouses warehouse);

	@DELETE("warehouses/delete/{id}")
	public Call<Void> delete(@Path("id") Long id);

	@GET("warehouses/find-all")
	public Call<List<Warehouses>> findAll();

	@GET("warehouses/find-by-id/{id}")
	public Call<Warehouses> findById(@Path("id") Long id);

	@GET("warehouses/find-by-company-id/{companyId}")
	public Call<List<Warehouses>> findByCompanyId(@Path("companyId") Long companyId);

}
