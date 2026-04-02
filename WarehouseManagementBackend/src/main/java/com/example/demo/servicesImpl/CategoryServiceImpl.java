package com.example.demo.servicesImpl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.CategoriesInsertDTO;
import com.example.demo.entities.Categories;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public boolean create(CategoriesInsertDTO categoryInsertDTO) {
		try {
			Categories category = modelMapper.map(categoryInsertDTO, Categories.class);
			categoryRepository.save(category);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public boolean update(CategoriesDTO categoryDTO) {
		try {
			Categories category = modelMapper.map(categoryDTO, Categories.class);
			categoryRepository.save(category);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean delete(Long id) {
		try {
			categoryRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<CategoriesDTO> findAll() {
		List<Categories> categories = categoryRepository.findAll();
		return modelMapper.map(categories, new TypeToken<List<CategoriesDTO>>() {}.getType());
	}

	@Override
	public CategoriesDTO findById(Long id) {
		Categories category = categoryRepository.findById(id).get();
		return modelMapper.map(category, CategoriesDTO.class);
	}

	@Override
	public List<CategoriesDTO> findByCompanyId(Long companyId) {
		List<Categories> categories = categoryRepository.findByCompanyId(companyId);
		return modelMapper.map(categories, new TypeToken<List<CategoriesDTO>>() {}.getType());
	}

}
