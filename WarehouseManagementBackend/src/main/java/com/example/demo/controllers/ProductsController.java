package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.services.ProductService;

import jakarta.servlet.http.HttpSession;

@RestController()
@RequestMapping("wms_sem4/products")
public class ProductsController {
	
	@Autowired
	private ProductService productService;
	
	@Autowired
	private HttpSession httpSession;

	@PostMapping(value = "filter-product-comp", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ProductsDTO>> filterProductComp(@RequestBody ProductsDTO productDTO){
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			System.out.println(auth);
			Long companyId = Long.parseLong(httpSession.getAttribute("companyId").toString());
			return new ResponseEntity<List<ProductsDTO>>(productService.filterProductComp(
					companyId, 
					productDTO.getSku(),
					productDTO.getBarcode(), 
					productDTO.getName(), 
					productDTO.getCategoryId(), 
					productDTO.getUnitId(), 
					productDTO.getCostPrice(), 
					productDTO.getSalePrice(), 
					productDTO.getStatus()),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<ProductsDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody ProductsInsertDTO productInsertDTO) {
		try {
			if (productService.create(productInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping(value = "update", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> update(@RequestBody ProductsDTO productDTO) {
		try {
			if (productService.update(productDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@DeleteMapping(value = "delete/{id}")
	public ResponseEntity<List<Void>> delete(@PathVariable("id") Long id) {
		try {
			if (productService.delete(id)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ProductsDTO>> findAll() {
		try {
			return new ResponseEntity<List<ProductsDTO>>(productService.findAll(),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<ProductsDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<ProductsDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<ProductsDTO>(productService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<ProductsDTO>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "find-by-company-id/{companyId}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<ProductsDTO>> findByCompanyId(@PathVariable("companyId") Long companyId) {
		try {
			return new ResponseEntity<List<ProductsDTO>>(productService.findByCompanyId(companyId), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<List<ProductsDTO>>(HttpStatus.BAD_REQUEST);
		}
	}

}
