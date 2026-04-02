package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.GoodsIssueItemInsertDTO;

public interface GoodsIssueItemService {
	
	public boolean create(GoodsIssueItemInsertDTO goodsIssueItemInsertDTO);
	
	public List<GoodsIssueItemDTO> findAll();
	
	public List<GoodsIssueItemDTO> findAllByIssueId(Long issueId);

}
