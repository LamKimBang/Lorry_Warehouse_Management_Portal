package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.GoodsIssueItemAPI;
import com.example.demo.apis.ProductAPI;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsIssues;

import retrofit2.Response;

@Service
public class GoodsIssueItemServiceImpl implements GoodsIssueItemService {

	@Override
	public boolean create(GoodsIssueItems goodsIssueItem) {
		try {
			GoodsIssueItemAPI goodsIssueItemAPI = APIClient.getClient().create(GoodsIssueItemAPI.class);
			Response<Void> response = goodsIssueItemAPI.create(goodsIssueItem).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<GoodsIssueItems> findByGoodsIssueId(Long issueId) {
		try {
			GoodsIssueItemAPI goodsIssueItemAPI = APIClient.getClient().create(GoodsIssueItemAPI.class);
			Response<List<GoodsIssueItems>> response = goodsIssueItemAPI.findByGoodsIssueId(issueId).execute();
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
