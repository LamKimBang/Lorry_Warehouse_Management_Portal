package com.example.demo.servicesImpl;

import java.math.BigDecimal;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.entities.Products;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public List<ProductsDTO> filterProductComp(Long companyId, String sku, String barcode, String name, Long categoryId,
			Long unitId, BigDecimal costPrice, BigDecimal salePrice, Byte status) {
		List<Products> products = productRepository.filterProductComp(companyId, sku, barcode, name, categoryId,
				unitId, costPrice, salePrice, status);
		return modelMapper.map(products, new TypeToken<List<ProductsDTO>>() {}.getType());
	}

	@Override
	public boolean create(ProductsInsertDTO productInsertDTO) {
		try {
			Products product = modelMapper.map(productInsertDTO, Products.class);
			productRepository.save(product);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(ProductsDTO productDTO) {
		try {
			Products product = modelMapper.map(productDTO, Products.class);
			productRepository.save(product);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(Long id) {
		try {
			productRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<ProductsDTO> findAll() {
		List<Products> products = productRepository.findAll();
		return modelMapper.map(products, new TypeToken<List<ProductsDTO>>() {}.getType());
	}

	@Override
	public ProductsDTO findById(Long id) {
		Products product = productRepository.findById(id).get();
		return modelMapper.map(product, ProductsDTO.class);
	}

	@Override
	public List<ProductsDTO> findByCompanyId(Long companyId) {
		List<Products> products = productRepository.findByCompanyId(companyId);
		return modelMapper.map(products, new TypeToken<List<ProductsDTO>>() {}.getType());
	}

}
