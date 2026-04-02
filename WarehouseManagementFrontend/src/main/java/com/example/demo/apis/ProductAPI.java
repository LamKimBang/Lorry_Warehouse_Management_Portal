package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.Products;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ProductAPI {
	
	@POST("products/create")
	public Call<Void> create(@Body Products product);

	@PUT("products/update")
	public Call<Void> update(@Body Products product);

	@DELETE("products/delete/{id}")
	public Call<Void> delete(@Path("id") Long id);

	@GET("products/find-all")
	public Call<List<Products>> findAll();

	@POST("products/filter-product-comp")
	public Call<List<Products>> filter(@Body Products product);

	@GET("products/find-by-id/{id}")
	public Call<Products> findById(@Path("id") Long id);

	@GET("products/find-by-company-id/{companyId}")
	public Call<List<Products>> findByCompanyId(@Path("companyId") Long companyId);

}
