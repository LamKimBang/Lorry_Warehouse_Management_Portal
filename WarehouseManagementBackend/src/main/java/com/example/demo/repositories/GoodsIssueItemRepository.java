package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.GoodsIssueItems;
//import com.example.demo.entities.GoodsIssueItems;

public interface GoodsIssueItemRepository extends JpaRepository<GoodsIssueItems, Long>{
	
	@Query("""
			SELECT i FROM GoodsIssueItems i
		    WHERE i.goodsIssues.id = :issueId
			""")
	public List<GoodsIssueItems> findAllByIssueId(
			@Param("issueId") Long issueId
			);
	
	
	

}
