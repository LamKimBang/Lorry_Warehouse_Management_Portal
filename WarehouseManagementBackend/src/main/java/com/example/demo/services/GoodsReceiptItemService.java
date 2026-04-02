package com.example.demo.services;

import java.util.List;

import com.example.demo.dtos.GoodsIssueItemInsertDTO;
import com.example.demo.dtos.GoodsReceiptItemDTO;
import com.example.demo.dtos.GoodsReceiptItemInsertDTO;

public interface GoodsReceiptItemService {

	public boolean create(GoodsReceiptItemInsertDTO goodsReceiptItemInsertDTO);
	
	public List<GoodsReceiptItemDTO> findAll();
	
	public List<GoodsReceiptItemDTO> findAllByReceiptId(Long receiptId);

}
