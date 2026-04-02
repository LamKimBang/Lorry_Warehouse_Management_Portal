package com.example.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.apis.APIClient;
import com.example.demo.apis.CategoryAPI;
import com.example.demo.apis.GoodsIssueAPI;
import com.example.demo.apis.ProductAPI;
import com.example.demo.entities.Categories;
import com.example.demo.entities.GoodsIssues;

import retrofit2.Response;

@Service
public class GoodsIssueServiceImpl implements GoodsIssueService {

	@Override
	public boolean create(GoodsIssues goodsIssues) {
		try {
			GoodsIssueAPI goodsIssueAPI = APIClient.getClient().create(GoodsIssueAPI.class);
			Response<Void> response = goodsIssueAPI.create(goodsIssues).execute();
			return response.isSuccessful();
		} catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public GoodsIssues findById(Long id) {
		try {
			GoodsIssueAPI goodsIssueAPI = APIClient.getClient().create(GoodsIssueAPI.class);
			Response<GoodsIssues> response = goodsIssueAPI.findById(id).execute();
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
	public List<GoodsIssues> findByCompanyId() {
		try {
			GoodsIssueAPI goodsIssueAPI = APIClient.getClient().create(GoodsIssueAPI.class);
			Response<List<GoodsIssues>> response = goodsIssueAPI.findByCompanyId().execute();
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
