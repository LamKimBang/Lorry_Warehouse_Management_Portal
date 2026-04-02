package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.GoodsIssueInsertDTO;
import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.Products;
//import com.example.demo.entities.Products;
import com.example.demo.repositories.GoodsIssueRepository;
import com.example.demo.services.GoodsIssueService;

@Service
public class GoodsIssueServiceImpl implements GoodsIssueService {
	
	@Autowired
	private GoodsIssueRepository goodsIssueRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(GoodsIssueInsertDTO goodsIssueInsertDTO) {
		try {
			GoodsIssues goodsIssue = modelMapper.map(goodsIssueInsertDTO, GoodsIssues.class);
			goodsIssueRepository.save(goodsIssue);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(GoodsIssueDTO goodsIssueDTO) {
		try {
			GoodsIssues goodsIssue = modelMapper.map(goodsIssueDTO, GoodsIssues.class);
			goodsIssueRepository.save(goodsIssue);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public List<GoodsIssueDTO> findAll() {
		List<GoodsIssues> goodsIssues = goodsIssueRepository.findAll();
		return modelMapper.map(goodsIssues, new TypeToken<List<GoodsIssueDTO>>() {}.getType());
	}

	@Override
	public GoodsIssueDTO findById(Long id) {
		GoodsIssues goodsIssue = goodsIssueRepository.findById(id).get();
		return modelMapper.map(goodsIssue, GoodsIssueDTO.class);
	}

	@Override
	public List<GoodsIssueDTO> findAllComp(Long companyId) {
		List<GoodsIssues> goodsIssues = goodsIssueRepository.findAllComp(companyId);
		return modelMapper.map(goodsIssues, new TypeToken<List<GoodsIssueDTO>>() {}.getType());
	}

	@Override
	public GoodsIssueDTO findByIdComp(Long companyId, Long id) {
		GoodsIssues goodsIssue = goodsIssueRepository.findByIdComp(companyId, id);
		return modelMapper.map(goodsIssue, GoodsIssueDTO.class);
	}

	
	
	//create

	
	
	

}
