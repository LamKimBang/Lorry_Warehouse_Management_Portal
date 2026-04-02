package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.GoodsIssueInsertDTO;

public interface GoodsIssueService {

	public boolean create(GoodsIssueInsertDTO goodsIssueInsertDTO);
	
	public boolean update(GoodsIssueDTO goodsIssueDTO);
	
	public List<GoodsIssueDTO> findAll();
	
	public GoodsIssueDTO findById(Long id);
	
	public List<GoodsIssueDTO> findAllComp(Long companyId);
	
	public GoodsIssueDTO findByIdComp(Long companyId, Long id);

}
