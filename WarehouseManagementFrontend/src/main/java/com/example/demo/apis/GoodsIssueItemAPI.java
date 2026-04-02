package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.Products;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface GoodsIssueItemAPI {

	@POST("goodsissueitems/create")
	public Call<Void> create(@Body GoodsIssueItems goodsIssueItems);

	@GET("goodsissueitems/find-all-by-issue-id/{issueId}")
	public Call<List<GoodsIssueItems>> findByGoodsIssueId(@Path("issueId") Long issueId);

}
