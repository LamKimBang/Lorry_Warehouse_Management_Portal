package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.GoodsIssueItemInsertDTO;
//import com.example.demo.dtos.CategoriesDTO;
//import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.GoodsReceiptItemDTO;
import com.example.demo.dtos.GoodsReceiptItemInsertDTO;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsReceiptItems;
//import com.example.demo.dtos.GoodsIssueItemDTO;
//import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.repositories.GoodsReceiptItemRepository;
//import com.example.demo.dtos.ProductsDTO;
//import com.example.demo.entities.Categories;
//import com.example.demo.entities.Companies;
//import com.example.demo.entities.GoodsIssueItems;
//import com.example.demo.repositories.GoodsIssueItemRepository;
//import com.example.demo.entities.Products;
//import com.example.demo.entities.Products;
//import com.example.demo.repositories.CategoryRepository;
//import com.example.demo.services.GoodsIssueItemService;
//import com.example.demo.services.CategoryService;
import com.example.demo.services.GoodsReceiptItemService;

@Service
public class GoodsReceiptItemServiceImpl implements GoodsReceiptItemService {
	
	@Autowired
	private GoodsReceiptItemRepository goodsReceiptItemRepository;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(GoodsReceiptItemInsertDTO goodsReceiptItemInsertDTO) {
		try {
			GoodsReceiptItems goodsReceiptItem = modelMapper.map(goodsReceiptItemInsertDTO, GoodsReceiptItems.class);
			goodsReceiptItemRepository.save(goodsReceiptItem);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<GoodsReceiptItemDTO> findAll() {
		List<GoodsReceiptItems> goodsReceiptItems = goodsReceiptItemRepository.findAll();
		return modelMapper.map(goodsReceiptItems, new TypeToken<List<GoodsReceiptItemDTO>>() {}.getType());
	}

	@Override
	public List<GoodsReceiptItemDTO> findAllByReceiptId(Long receiptId) {
		List<GoodsReceiptItems> goodsReceiptItems = goodsReceiptItemRepository.findAllByReceiptId(receiptId);
		return modelMapper.map(goodsReceiptItems, new TypeToken<List<GoodsReceiptItemDTO>>() {}.getType());
	}

	

	
	
	

}
