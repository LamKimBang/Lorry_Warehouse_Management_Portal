package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface InventoryAPI {
	
	@POST("inventories/create")
	public Call<Void> create(@Body Inventories inventory);

	@PUT("inventories/update")
	public Call<Void> update(@Body Inventories inventory);

	@DELETE("inventories/delete/{id}")
	public Call<Void> delete(@Path("id") Long id);

	@GET("inventories/find-by-id/{id}")
	public Call<Inventories> findById(@Path("id") Long id);

	@GET("inventories/find-by-product-id-and-warehouse-id/{productId}/{warehouseId}")
	public Call<Inventories> findByProductIdAndWarehouseId(@Path("productId") Long productId, @Path("warehouseId") Long warehouseId);

	@GET("inventories/find-by-company-id/{companyId}")
	public Call<List<Inventories>> findByCompanyId(@Path("companyId") Long companyId);

}
