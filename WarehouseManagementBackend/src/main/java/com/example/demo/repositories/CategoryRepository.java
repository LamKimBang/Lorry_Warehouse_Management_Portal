package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Categories;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Long>{
	
	@Query("FROM Categories WHERE name = :name")
	public Categories findByName(String name);

	@Query("FROM Categories WHERE companies.id = :companyId")
	public List<Categories> findByCompanyId(Long companyId);

}
