package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.GoodsReceipts;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface GoodsReceiptAPI {

	@POST("goodsreceipts/create")
	public Call<Void> create(@Body GoodsReceipts goodsReceipt);

	@PUT("goodsreceipts/update")
	public Call<Void> update(@Body GoodsReceipts goodsReceipt);
	
	@GET("goodsreceipts/find-by-id/{id}")
	public Call<GoodsReceipts> findById(@Path("id") Long id);
	
	@GET("goodsreceipts/find-all-comp")
	public Call<List<GoodsReceipts>> findByCompanyId();
	
}
