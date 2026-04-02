package com.example.demo.controllers.companyadmin;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entities.Categories;
import com.example.demo.entities.Inventories;
import com.example.demo.entities.Users;
import com.example.demo.services.CategoryService;
import com.example.demo.services.InventoryService;
import com.example.demo.services.ProductService;
import com.example.demo.services.UserService;
import com.example.demo.services.WarehouseService;

import jakarta.servlet.http.HttpSession;
import kotlin.time.Instant;

@Controller
@RequestMapping({"company-admin/inventory"})
public class InventoryCompanyAdminController {
	
	@Autowired
	private InventoryService inventoryService;
	
	@Autowired
	private ProductService productService;

	@Autowired
	private WarehouseService warehouseService;

	@Autowired
	private UserService userService;

	@GetMapping({"list"})
	public String list(ModelMap modelMap, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		List<Inventories> inventories = inventoryService.findByCompanyId(user.getCompanyId());
		
		modelMap.put("inventories", inventories);
		return "company_admin/inventory/list";
	}

	@GetMapping({"add"})
	public String add(ModelMap modelMap, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		modelMap.put("inventory", new Inventories());
		modelMap.put("products", productService.findByCompanyId(user.getCompanyId()));
		modelMap.put("warehouses", warehouseService.findByCompanyId(user.getCompanyId()));
		return "company_admin/inventory/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("inventory") Inventories inventory, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		inventory.setCompanyId(user.getCompanyId());
		inventory.setQuantity(0);
		
		if (inventoryService.create(inventory)) {
			return "redirect:/company-admin/inventory/list";
		} else {
			return "redirect:/company-admin/inventory/add";
		}
	}

	@GetMapping({"edit/{id}"})
	public String edit(@PathVariable("id") Long id, ModelMap modelMap, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		modelMap.put("inventory", inventoryService.findById(id));
		modelMap.put("products", productService.findByCompanyId(user.getCompanyId()));
		modelMap.put("warehouses", warehouseService.findByCompanyId(user.getCompanyId()));
		return "company_admin/inventory/edit";
	}

	@PostMapping({"edit"})
	public String edit(@ModelAttribute("inventory") Inventories inventory, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		if (inventoryService.update(inventory)) {
			return "redirect:/company-admin/inventory/list";
		} else {
			return "redirect:/company-admin/inventory/edit";
		}
	}

	@GetMapping({"delete/{id}"})
	public String delete(@PathVariable("id") Long id, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		inventoryService.delete(id);
		return "redirect:/company-admin/inventory/list";
	}
	
}