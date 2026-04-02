package com.example.demo.controllers;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.dtos.GoodsIssueItemInsertDTO;
import com.example.demo.dtos.ProductsInsertDTO;
//import com.example.demo.dtos.GoodsIssueItemDTO;
import com.example.demo.services.GoodsIssueItemService;
//import com.example.demo.dtos.GoodsIssueItemDTO;
//import com.example.demo.services.goodIssueService;
//import com.example.demo.services.GoodsIssueService;

import jakarta.servlet.http.HttpSession;

@RestController()
@RequestMapping("wms_sem4/goodsissueitems")
public class GoodsIssueItemsController {

	@Autowired
	private GoodsIssueItemService goodsIssueItemService;
	@Autowired
	private HttpSession httpSession;

	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody GoodsIssueItemInsertDTO goodsIssueItemInsertDTO) {
		try {
			if (goodsIssueItemService.create(goodsIssueItemInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsIssueItemDTO>> findAll() {
		try {
			return new ResponseEntity<List<GoodsIssueItemDTO>>(goodsIssueItemService.findAll(),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<GoodsIssueItemDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all-by-issue-id/{issueId}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<GoodsIssueItemDTO>> findAllByIssueId(
			@PathVariable("issueId") Long issueId
//			HttpServletRequest httpRequest
			){
				try {
					Authentication auth = SecurityContextHolder.getContext().getAuthentication();
					System.out.println(auth);
//					Long issueId = Long.parseLong(httpSession.getAttribute("companyd").toString());
		//			Categories category = categoryRepository.findByName(categoryName);
					return new ResponseEntity<List<GoodsIssueItemDTO>>(goodsIssueItemService.findAllByIssueId(issueId),HttpStatus.OK);
				} catch (Exception e) {
					e.printStackTrace();
					return new ResponseEntity<List<GoodsIssueItemDTO>>(HttpStatus.BAD_REQUEST);
				}
			}

	
}
