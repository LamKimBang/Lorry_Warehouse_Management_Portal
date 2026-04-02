package com.example.demo.dtos;

import java.sql.Timestamp;

import com.example.demo.entities.Categories;
import com.example.demo.entities.Companies;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class GoodsReceiptDTO {
	
	private Long id;
	private Long supplierId;
	private String supplierName;
    private Long warehouseId;
	private String warehouseName;
    private String warehouseCode;
    private Long companyId;
    private String companyName;
    private String receiptNumber;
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
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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
	public String getReceiptNumber() {
		return receiptNumber;
	}
	public void setReceiptNumber(String receiptNumber) {
		this.receiptNumber = receiptNumber;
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
	public GoodsReceiptDTO(Long id, Long supplierId, String supplierName, Long warehouseId, String warehouseName, String warehouseCode,
			Long companyId, String companyName, String receiptNumber, Timestamp createdAt, Long createdById,
			String createdByName) {
		super();
		this.id = id;
		this.supplierId = supplierId;
		this.supplierName = supplierName;
		this.warehouseId = warehouseId;
		this.warehouseName = warehouseName;
		this.warehouseCode = warehouseCode;
		this.companyId = companyId;
		this.companyName = companyName;
		this.receiptNumber = receiptNumber;
		this.createdAt = createdAt;
		this.createdById = createdById;
		this.createdByName = createdByName;
	}
	public GoodsReceiptDTO() {
		super();
	}
	
	
	
	
    
    


}
