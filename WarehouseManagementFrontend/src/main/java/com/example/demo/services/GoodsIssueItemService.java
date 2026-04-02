package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.GoodsIssueItems;

public interface GoodsIssueItemService {

	public boolean create(GoodsIssueItems goodsIssueItem);

	public List<GoodsIssueItems> findByGoodsIssueId(Long issueId);

}
