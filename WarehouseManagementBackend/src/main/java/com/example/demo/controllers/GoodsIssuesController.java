package com.example.demo.controllers;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.GoodsIssueInsertDTO;
import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
//import com.example.demo.dtos.GoodsIssueDTO;
//import com.example.demo.services.goodIssueService;
import com.example.demo.services.GoodsIssueService;

import jakarta.servlet.http.HttpSession;

@RestController()
@RequestMapping("wms_sem4/goodsissues")
public class GoodsIssuesController {

	@Autowired
	private GoodsIssueService goodsIssueService;
	@Autowired
	private HttpSession httpSession;

	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody GoodsIssueInsertDTO goodsIssueInsertDTO) {
		try {
			goodsIssueInsertDTO.setCreatedAt(new Timestamp(System.currentTimeMillis()));
			if (goodsIssueService.create(goodsIssueInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping(value = "update", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> update(@RequestBody GoodsIssueDTO goodsIssueDTO) {
		try {
			if (goodsIssueService.update(goodsIssueDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsIssueDTO>> findAll() {
		try {
			return new ResponseEntity<List<GoodsIssueDTO>>(goodsIssueService.findAll(),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<GoodsIssueDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<GoodsIssueDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<GoodsIssueDTO>(goodsIssueService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<GoodsIssueDTO>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all-comp", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsIssueDTO>> findAllComp(
//			@RequestParam("goodIssueId") Long goodIssueId, 
//			HttpServletRequest httpRequest
			){
				try {
					Authentication auth = SecurityContextHolder.getContext().getAuthentication();
					System.out.println(auth);
					Long companyId = Long.parseLong(httpSession.getAttribute("companyId").toString());
		//			Categories category = categoryRepository.findByName(categoryName);
					return new ResponseEntity<List<GoodsIssueDTO>>(goodsIssueService.findAllComp(companyId),HttpStatus.OK);
				} catch (Exception e) {
					e.printStackTrace();
					return new ResponseEntity<List<GoodsIssueDTO>>(HttpStatus.BAD_REQUEST);
				}
			}
	
	@GetMapping(value = "find-by-id-comp/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<GoodsIssueDTO> findByIdComp(@PathVariable("id") Long id) {
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			System.out.println(auth);
			Long companyId = Long.parseLong(httpSession.getAttribute("companyId").toString());
			return new ResponseEntity<GoodsIssueDTO>(goodsIssueService.findByIdComp(companyId, id),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<GoodsIssueDTO>(HttpStatus.BAD_REQUEST);
		}
		
	}
	
}
