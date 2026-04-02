package com.example.demo.controllers;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CategoriesDTO;
import com.example.demo.dtos.InventoriesDTO;
import com.example.demo.dtos.InventoriesInsertDTO;
import com.example.demo.dtos.ProductsDTO;
import com.example.demo.dtos.ProductsInsertDTO;
import com.example.demo.services.InventoryService;

@RestController()
@RequestMapping("wms_sem4/inventories")
public class InventoryController {
	
	@Autowired
	private InventoryService inventoryService;

	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody InventoriesInsertDTO inventoriesInsertDTO) {
		try {
			inventoriesInsertDTO.setLastUpdated(new Timestamp(System.currentTimeMillis()));
			if (inventoryService.create(inventoriesInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping(value = "update", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> update(@RequestBody InventoriesDTO inventoriesDTO) {
		try {
			inventoriesDTO.setLastUpdated(new Timestamp(System.currentTimeMillis()));
			if (inventoryService.update(inventoriesDTO)) {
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
			if (inventoryService.delete(id)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<InventoriesDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<InventoriesDTO>(inventoryService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<InventoriesDTO>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "find-by-product-id-and-warehouse-id/{productId}/{warehouseId}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<InventoriesDTO> findByProductIdAndWarehouseId(@PathVariable("productId") Long productId, @PathVariable("warehouseId") Long warehouseId) {
		try {
			return new ResponseEntity<InventoriesDTO>(inventoryService.findByProductIdAndWarehouseId(productId, warehouseId), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<InventoriesDTO>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "find-by-company-id/{companyId}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<InventoriesDTO>> findByCompanyId(@PathVariable("companyId") Long companyId) {
		try {
			return new ResponseEntity<List<InventoriesDTO>>(inventoryService.findByCompanyId(companyId), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<List<InventoriesDTO>>(HttpStatus.BAD_REQUEST);
		}
	}

}
