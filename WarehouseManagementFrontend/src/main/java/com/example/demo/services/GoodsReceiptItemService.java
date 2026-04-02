package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.GoodsReceiptItems;

public interface GoodsReceiptItemService {

	public boolean create(GoodsReceiptItems goodsReceiptItem);

	public List<GoodsReceiptItems> findByGoodsReceiptId(Long receiptId);

}
