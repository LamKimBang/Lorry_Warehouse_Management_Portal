package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.GoodsIssueAPI;
import com.example.demo.apis.GoodsReceiptAPI;
import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.GoodsReceipts;

import retrofit2.Response;

@Service
public class GoodsReceiptServiceImpl implements GoodsReceiptService {

	@Override
	public boolean create(GoodsReceipts goodsReceipt) {
		try {
			GoodsReceiptAPI goodsReceiptAPI = APIClient.getClient().create(GoodsReceiptAPI.class);
			Response<Void> response = goodsReceiptAPI.create(goodsReceipt).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public GoodsReceipts findById(Long id) {
		try {
			GoodsReceiptAPI goodsReceiptAPI = APIClient.getClient().create(GoodsReceiptAPI.class);
			Response<GoodsReceipts> response = goodsReceiptAPI.findById(id).execute();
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

	@Override
	public List<GoodsReceipts> findByCompanyId() {
		try {
			GoodsReceiptAPI goodsReceiptAPI = APIClient.getClient().create(GoodsReceiptAPI.class);
			Response<List<GoodsReceipts>> response = goodsReceiptAPI.findByCompanyId().execute();
			if(response.isSuccessful()) {
				return response.body();
			} else {
				return null;
			}
		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
