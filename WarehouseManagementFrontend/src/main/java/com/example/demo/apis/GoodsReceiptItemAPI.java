package com.example.demo.apis;

import java.util.List;

import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsReceiptItems;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface GoodsReceiptItemAPI {

	@POST("goodsreceiptitems/create")
	public Call<Void> create(@Body GoodsReceiptItems GoodsReceiptItems);

	@GET("goodsreceiptitems/find-all-by-receipt-id/{receiptId}")
	public Call<List<GoodsReceiptItems>> findByGoodsReceiptId(@Path("receiptId") Long receiptId);

}
