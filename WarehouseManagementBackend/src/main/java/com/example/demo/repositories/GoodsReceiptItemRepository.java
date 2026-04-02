package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.GoodsReceiptItems;

public interface GoodsReceiptItemRepository extends JpaRepository<GoodsReceiptItems, Long>{
	
	@Query("""
			SELECT i FROM GoodsReceiptItems i
		    WHERE i.goodsReceipts.id = :receiptId
			""")
	public List<GoodsReceiptItems> findAllByReceiptId(
			@Param("receiptId") Long receiptId
			);
	
	
	

}
