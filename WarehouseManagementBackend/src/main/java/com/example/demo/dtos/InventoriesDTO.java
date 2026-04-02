package com.example.demo.dtos;

import java.sql.Timestamp;

public class InventoriesDTO {

	private Long id;
	private Integer quantity;
	private Timestamp lastUpdated;
	private Long companyId;
	private String companyName;
	private Long productId;
	private String productName;
	private Long warehouseId;
	private String warehouseName;

	public InventoriesDTO() {
		super();
	}

	public InventoriesDTO(Long id, Integer quantity, Timestamp lastUpdated, Long companyId, String companyName,
			Long productId, String productName, Long warehouseId, String warehouseName) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.lastUpdated = lastUpdated;
		this.companyId = companyId;
		this.companyName = companyName;
		this.productId = productId;
		this.productName = productName;
		this.warehouseId = warehouseId;
		this.warehouseName = warehouseName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Timestamp getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(Timestamp lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public Long getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Long getWarehouseId() {
		return warehouseId;
	}

	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}

	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

}
