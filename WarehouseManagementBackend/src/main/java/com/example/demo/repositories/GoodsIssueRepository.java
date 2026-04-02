package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.GoodsIssues;

public interface GoodsIssueRepository extends JpaRepository<GoodsIssues, Long>{
	
	@Query("""
			SELECT i FROM GoodsIssues i
		    WHERE i.companies.id = :companyId
			""")
	public List<GoodsIssues> findAllComp(
			@Param("companyId") Long companyId
			);
	
	@Query("""
			SELECT i FROM GoodsIssues i
		    WHERE i.companies.id = :companyId
			   AND i.id = :id
			""")
	public GoodsIssues findByIdComp(
			@Param("companyId") Long companyId,
			@Param("id") Long id
			);
	

}
