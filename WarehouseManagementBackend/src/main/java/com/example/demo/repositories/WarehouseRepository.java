package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Warehouses;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouses, Long>{

	@Query("FROM Warehouses WHERE companies.id = :companyId")
	public List<Warehouses> findByCompanyId(Long companyId);

}
