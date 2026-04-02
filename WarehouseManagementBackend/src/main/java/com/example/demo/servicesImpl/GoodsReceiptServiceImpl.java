package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.GoodsReceiptInsertDTO;
//import com.example.demo.dtos.CategoriesDTO;
//import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.ProductsDTO;
//import com.example.demo.entities.Categories;
import com.example.demo.entities.Companies;
import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.GoodsReceipts;
//import com.example.demo.entities.GoodsReceipts;
import com.example.demo.entities.Products;
import com.example.demo.repositories.GoodsReceiptRepository;
//import com.example.demo.entities.Products;
//import com.example.demo.repositories.CategoryRepository;
//import com.example.demo.repositories.goodsReceiptRepository;
//import com.example.demo.services.CategoryService;
//import com.example.demo.services.GoodsReceiptservice;
import com.example.demo.services.GoodsReceiptService;

@Service
public class GoodsReceiptServiceImpl implements GoodsReceiptService {
	
	@Autowired
	private GoodsReceiptRepository goodsReceiptRepository;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(GoodsReceiptInsertDTO goodsIssueInsertDTO) {
		try {
			GoodsReceipts goodsReceipt = modelMapper.map(goodsIssueInsertDTO, GoodsReceipts.class);
			goodsReceiptRepository.save(goodsReceipt);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(GoodsReceiptDTO goodsReceiptDTO) {
		try {
			GoodsReceipts goodsReceipt = modelMapper.map(goodsReceiptDTO, GoodsReceipts.class);
			goodsReceiptRepository.save(goodsReceipt);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<GoodsReceiptDTO> findAll() {
		List<GoodsReceipts> GoodsReceipts = goodsReceiptRepository.findAll();
		return modelMapper.map(GoodsReceipts, new TypeToken<List<GoodsReceiptDTO>>() {}.getType());
	}

	@Override
	public GoodsReceiptDTO findById(Long id) {
		GoodsReceipts goodsIssue = goodsReceiptRepository.findById(id).get();
		return modelMapper.map(goodsIssue, GoodsReceiptDTO.class);
	}

	@Override
	public List<GoodsReceiptDTO> findAllComp(Long companyId) {
		List<GoodsReceipts> GoodsReceipts = goodsReceiptRepository.findAllComp(companyId);
		return modelMapper.map(GoodsReceipts, new TypeToken<List<GoodsReceiptDTO>>() {}.getType());
	}

	@Override
	public GoodsReceiptDTO findByIdComp(Long companyId, Long id) {
		GoodsReceipts goodsIssue = goodsReceiptRepository.findByIdComp(companyId, id);
		return modelMapper.map(goodsIssue, GoodsReceiptDTO.class);
	}

}
