package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.Products;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface GoodsIssueAPI {

	@POST("goodsissues/create")
	public Call<Void> create(@Body GoodsIssues goodsIssue);

	@PUT("goodsissues/update")
	public Call<Void> update(@Body GoodsIssues goodsIssue);

	@GET("goodsissues/find-by-id/{id}")
	public Call<GoodsIssues> findById(@Path("id") Long id);
	
	@GET("goodsissues/find-all-comp")
	public Call<List<GoodsIssues>> findByCompanyId();

}
