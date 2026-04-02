package com.example.demo.controllers;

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
import com.example.demo.dtos.CategoriesInsertDTO;
import com.example.demo.dtos.WarehousesDTO;
import com.example.demo.dtos.WarehousesInsertDTO;
import com.example.demo.services.WarehouseService;

@RestController()
@RequestMapping("wms_sem4/warehouses")
public class WarehousesController {

	@Autowired
	private WarehouseService warehouseService;
	
	@PostMapping(value = "create", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> create(@RequestBody WarehousesInsertDTO warehouseInsertDTO) {
		try {
			if (warehouseService.create(warehouseInsertDTO)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}

	@PutMapping(value = "update", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Void>> update(@RequestBody WarehousesDTO warehouseDTO) {
		try {
			if (warehouseService.update(warehouseDTO)) {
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
			if (warehouseService.delete(id)) {
				return new ResponseEntity<List<Void>>(HttpStatus.OK);
			} else {
				return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
			}
		} catch(Exception e) {
			return new ResponseEntity<List<Void>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-all", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<WarehousesDTO>> findAll() {
		try {
			return new ResponseEntity<List<WarehousesDTO>>(warehouseService.findAll(),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<List<WarehousesDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<WarehousesDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<WarehousesDTO>(warehouseService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<WarehousesDTO>(HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping(value = "find-by-company-id/{companyId}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<WarehousesDTO>> findByCompanyId(@PathVariable("companyId") Long companyId) {
		try {
			return new ResponseEntity<List<WarehousesDTO>>(warehouseService.findByCompanyId(companyId), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<List<WarehousesDTO>>(HttpStatus.BAD_REQUEST);
		}
	}
	
}
