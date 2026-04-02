package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entities.Inventories;

public interface InventoryRepository extends JpaRepository<Inventories, Long> {
	
	@Query("FROM Inventories WHERE companies.id = :companyId")
	public List<Inventories> findByCompanyId(Long companyId);

	@Query("FROM Inventories WHERE products.id = :productId AND warehouses.id = :warehouseId")
	public Inventories findByProductIdAndWarehouseId(Long productId, Long warehouseId);

}
