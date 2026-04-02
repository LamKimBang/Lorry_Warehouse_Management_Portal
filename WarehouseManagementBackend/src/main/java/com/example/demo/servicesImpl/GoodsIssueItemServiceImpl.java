package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.GoodsIssueItemInsertDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.Products;
//import com.example.demo.dtos.ProductsDTO;
//import com.example.demo.entities.Categories;
//import com.example.demo.entities.Companies;
import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.repositories.GoodsIssueItemRepository;
//import com.example.demo.entities.Products;
//import com.example.demo.entities.Products;
//import com.example.demo.repositories.CategoryRepository;
import com.example.demo.services.GoodsIssueItemService;
//import com.example.demo.services.CategoryService;

@Service
public class GoodsIssueItemServiceImpl implements GoodsIssueItemService {
	
	@Autowired
	private GoodsIssueItemRepository goodsIssueItemRepository;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(GoodsIssueItemInsertDTO goodsIssueItemInsertDTO) {
		try {
			GoodsIssueItems goodsIssueItem = modelMapper.map(goodsIssueItemInsertDTO, GoodsIssueItems.class);
			goodsIssueItemRepository.save(goodsIssueItem);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<GoodsIssueItemDTO> findAll() {
		List<GoodsIssueItems> goodsIssueItems = goodsIssueItemRepository.findAll();
		return modelMapper.map(goodsIssueItems, new TypeToken<List<GoodsIssueItemDTO>>() {}.getType());
	}

	@Override
	public List<GoodsIssueItemDTO> findAllByIssueId(Long issueId) {
		List<GoodsIssueItems> goodsIssueItems = goodsIssueItemRepository.findAllByIssueId(issueId);
		return modelMapper.map(goodsIssueItems, new TypeToken<List<GoodsIssueItemDTO>>() {}.getType());
	}

	

	
	
	

}
