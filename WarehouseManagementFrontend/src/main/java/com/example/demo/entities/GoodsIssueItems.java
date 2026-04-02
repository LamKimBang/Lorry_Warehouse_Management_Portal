package com.example.demo.entities;

import java.math.BigDecimal;
import java.sql.Timestamp;

import com.example.demo.entities.Categories;

public class GoodsIssueItems {
	
	private Long id;
	private Long issueId;
	private String issueNumber;
	private Long productId;
	private String productSku;
	private String productName;
	private Integer quantity;
	private BigDecimal unitPrice;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getIssueId() {
		return issueId;
	}
	public void setIssueId(Long issueId) {
		this.issueId = issueId;
	}
	public String getIssueNumber() {
		return issueNumber;
	}
	public void setIssueNumber(String issueNumber) {
		this.issueNumber = issueNumber;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public String getProductSku() {
		return productSku;
	}
	public void setProductSku(String productSku) {
		this.productSku = productSku;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public BigDecimal getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}
	public GoodsIssueItems(Long id, Long issueId, String issueNumber, Long productId, String productSku,
			String productName, Integer quantity, BigDecimal unitPrice) {
		super();
		this.id = id;
		this.issueId = issueId;
		this.issueNumber = issueNumber;
		this.productId = productId;
		this.productSku = productSku;
		this.productName = productName;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
	}
	public GoodsIssueItems() {
		super();
	}
	
	
	


}
