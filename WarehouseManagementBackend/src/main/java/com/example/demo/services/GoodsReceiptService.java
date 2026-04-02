package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.GoodsIssueInsertDTO;
import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.GoodsReceiptInsertDTO;

public interface GoodsReceiptService {

	public boolean create(GoodsReceiptInsertDTO goodsIssueInsertDTO);

	public boolean update(GoodsReceiptDTO goodsReceiptDTO);
	
	public List<GoodsReceiptDTO> findAll();
	
	public GoodsReceiptDTO findById(Long id);
	
	public List<GoodsReceiptDTO> findAllComp(Long companyId);
	
	public GoodsReceiptDTO findByIdComp(Long companyId, Long id);

}
