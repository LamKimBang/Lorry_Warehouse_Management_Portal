package com.example.demo.controllers.companyadmin;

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
import com.example.demo.entities.Users;
import com.example.demo.entities.Warehouses;
import com.example.demo.services.UserService;
import com.example.demo.services.WarehouseService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"company-admin/warehouse"})
public class WarehouseComapnyAdminController {
	
	@Autowired
	private WarehouseService warehouseService;

	@Autowired
	private UserService userService;

	@Autowired
	private HttpSession session;

	@GetMapping({"list"})
	public String list(ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		List<Warehouses> warehouses = warehouseService.findByCompanyId(user.getCompanyId());
		
		modelMap.put("warehouses", warehouses);
		return "company_admin/warehouse/list";
	}

	@GetMapping({"add"})
	public String add(ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		modelMap.put("warehouse", new Warehouses());
		return "company_admin/warehouse/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("warehouse") Warehouses warehouse) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		warehouse.setCompanyId(user.getCompanyId());
		
		if (warehouseService.create(warehouse)) {
			return "redirect:/company-admin/warehouse/list";
		} else {
			return "redirect:/company-admin/warehouse/add";
		}
	}

	@GetMapping({"edit/{id}"})
	public String edit(@PathVariable("id") Long id, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		modelMap.put("warehouse", warehouseService.findById(id));
		return "company_admin/warehouse/edit";
	}

	@PostMapping({"edit"})
	public String edit(@ModelAttribute("category") Warehouses warehouse) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		if (warehouseService.update(warehouse)) {
			return "redirect:/company-admin/warehouse/list";
		} else {
			return "redirect:/company-admin/warehouse/edit";
		}
	}

	@GetMapping({"delete/{id}"})
	public String delete(@PathVariable("id") Long id) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		warehouseService.delete(id);
		return "redirect:/company-admin/warehouse/list";
	}

}
