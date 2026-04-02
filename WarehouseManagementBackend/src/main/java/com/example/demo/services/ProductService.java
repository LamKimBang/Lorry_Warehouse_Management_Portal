package com.example.demo.services;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;

public interface ProductService {

	public List<ProductsDTO> filterProductComp(
			Long companyId, 
			String sku,
			String barcode, 
			String name, 
			Long categoryId, 
			Long unitId, 
			BigDecimal costPrice, 
			BigDecimal salePrice, 
			Byte status
			);
	
	public boolean create(ProductsInsertDTO productInsertDTO);
	
	public boolean update(ProductsDTO productDTO);

	public boolean delete(Long id);
	
	public List<ProductsDTO> findAll();
	
	public ProductsDTO findById(Long id);

	public List<ProductsDTO> findByCompanyId(Long companyId);

}
