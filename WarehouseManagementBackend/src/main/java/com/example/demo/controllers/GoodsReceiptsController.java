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

//import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.GoodsIssueDTO;
import com.example.demo.dtos.GoodsIssueInsertDTO;
import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.dtos.GoodsReceiptInsertDTO;
//import com.example.demo.dtos.GoodsReceiptDTO;
//import com.example.demo.dtos.GoodsReceiptDTO;
import com.example.demo.services.GoodsReceiptService;

import jakarta.servlet.http.HttpSession;

@RestController()
@RequestMapping("wms_sem4/goodsreceipts")
public class GoodsReceiptsController {

	@Autowired
	private GoodsReceiptService goodsReceiptService;
	@Autowired
	private HttpSession httpSession;

	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody GoodsReceiptInsertDTO goodsReceiptInsertDTO) {
		try {
			goodsReceiptInsertDTO.setCreatedAt(new Timestamp(System.currentTimeMillis()));
			if (goodsReceiptService.create(goodsReceiptInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping(value = "update", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> update(@RequestBody GoodsReceiptDTO goodsReceiptDTO) {
		try {
			if (goodsReceiptService.update(goodsReceiptDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsReceiptDTO>> findAll() {
		try {
			return new ResponseEntity<List<GoodsReceiptDTO>>(goodsReceiptService.findAll(),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<GoodsReceiptDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<GoodsReceiptDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<GoodsReceiptDTO>(goodsReceiptService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<GoodsReceiptDTO>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all-comp", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsReceiptDTO>> findAllComp(){
				try {
					Authentication auth = SecurityContextHolder.getContext().getAuthentication();
					System.out.println(auth);
					Long companyId = Long.parseLong(httpSession.getAttribute("companyId").toString());
		//			Categories category = categoryRepository.findByName(categoryName);
					return new ResponseEntity<List<GoodsReceiptDTO>>(goodsReceiptService.findAllComp(companyId),HttpStatus.OK);
				} catch (Exception e) {
					e.printStackTrace();
					return new ResponseEntity<List<GoodsReceiptDTO>>(HttpStatus.BAD_REQUEST);
				}
			}
	
	@GetMapping(value = "find-by-id-comp/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<GoodsReceiptDTO> findByIdComp(@PathVariable("id") Long id) {
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			System.out.println(auth);
			Long companyId = Long.parseLong(httpSession.getAttribute("companyId").toString());
			return new ResponseEntity<GoodsReceiptDTO>(goodsReceiptService.findByIdComp(companyId, id),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<GoodsReceiptDTO>(HttpStatus.BAD_REQUEST);
		}
		
	}
	
}
