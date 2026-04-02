package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.GoodsIssueItemAPI;
import com.example.demo.apis.GoodsReceiptItemAPI;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsReceiptItems;

import retrofit2.Response;

@Service
public class GoodsReceiptItemServiceImpl implements GoodsReceiptItemService {

	@Override
	public boolean create(GoodsReceiptItems goodsReceiptItem) {
		try {
			GoodsReceiptItemAPI goodsReceiptItemAPI = APIClient.getClient().create(GoodsReceiptItemAPI.class);
			Response<Void> response = goodsReceiptItemAPI.create(goodsReceiptItem).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<GoodsReceiptItems> findByGoodsReceiptId(Long receiptId) {
		try {
			GoodsReceiptItemAPI goodsReceiptItemAPI = APIClient.getClient().create(GoodsReceiptItemAPI.class);
			Response<List<GoodsReceiptItems>> response = goodsReceiptItemAPI.findByGoodsReceiptId(receiptId).execute();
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

}
