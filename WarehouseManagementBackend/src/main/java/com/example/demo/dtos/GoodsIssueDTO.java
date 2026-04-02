package com.example.demo.dtos;

import java.sql.Timestamp;

public class GoodsIssueDTO {

	private Long id;
	private Long truckId;
	private String truckPlate;
	private Long warehouseId;
	private String warehouseName;
	private String warehouseCode;
	private Long customerId;
	private String customerName;
	private Long companyId;
	private String companyName;
	private String issueNumber;
	private Timestamp createdAt;
	private Long createdById;
	private String createdByName;
//	private Long deliveryOrderId;
//	private String deliveryOrderCode;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTruckId() {
		return truckId;
	}

	public void setTruckId(Long truckId) {
		this.truckId = truckId;
	}

	public String getTruckPlate() {
		return truckPlate;
	}

	public void setTruckPlate(String truckPlate) {
		this.truckPlate = truckPlate;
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

	public String getWarehouseCode() {
		return warehouseCode;
	}

	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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

	public String getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(String issueNumber) {
		this.issueNumber = issueNumber;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	public Long getCreatedById() {
		return createdById;
	}

	public void setCreatedById(Long createdById) {
		this.createdById = createdById;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public GoodsIssueDTO(Long id, Long truckId, String truckPlate, Long warehouseId, String warehouseName, String warehouseCode,
			Long customerId, String customerName, Long companyId, String companyName, String issueNumber,
			Timestamp createdAt, Long createdById, String createdByName) {
		super();
		this.id = id;
		this.truckId = truckId;
		this.truckPlate = truckPlate;
		this.warehouseId = warehouseId;
		this.warehouseName = warehouseName;
		this.warehouseCode = warehouseCode;
		this.customerId = customerId;
		this.customerName = customerName;
		this.companyId = companyId;
		this.companyName = companyName;
		this.issueNumber = issueNumber;
		this.createdAt = createdAt;
		this.createdById = createdById;
		this.createdByName = createdByName;
	}

	public GoodsIssueDTO() {
		super();
	}

}
