package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.GoodsReceipts;

public interface GoodsReceiptService {

	public boolean create(GoodsReceipts goodsReceipt);

	public GoodsReceipts findById(Long id);

	public List<GoodsReceipts> findByCompanyId();

}
