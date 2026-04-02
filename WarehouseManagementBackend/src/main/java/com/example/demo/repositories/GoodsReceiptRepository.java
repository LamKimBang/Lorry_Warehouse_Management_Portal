package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.GoodsReceipts;

public interface GoodsReceiptRepository extends JpaRepository<GoodsReceipts, Long>{
	
	@Query("""
			SELECT i FROM GoodsReceipts i
		    WHERE i.companies.id = :companyId
			""")
	public List<GoodsReceipts> findAllComp(
			@Param("companyId") Long companyId
			);
	
	@Query("""
			SELECT i FROM GoodsReceipts i
		    WHERE i.companies.id = :companyId
			   AND i.id = :id
			""")
	public GoodsReceipts findByIdComp(
			@Param("companyId") Long companyId,
			@Param("id") Long id
			);
	

}
