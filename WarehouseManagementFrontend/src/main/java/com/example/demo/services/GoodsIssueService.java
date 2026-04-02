package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.GoodsIssues;

public interface GoodsIssueService {

	public boolean create(GoodsIssues goodsIssue);

	public GoodsIssues findById(Long id);

	public List<GoodsIssues> findByCompanyId();

}
