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
import com.example.demo.services.CategoryService;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"company-admin/category"})
public class CategoryCompanyAdminController {
	
	@Autowired
	private CategoryService categoryService;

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
		List<Categories> categories = categoryService.findByCompanyId(user.getCompanyId());
		
		modelMap.put("categories", categories);
		return "company_admin/category/list";
	}

	@GetMapping({"add"})
	public String add(ModelMap modelMap, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		modelMap.put("category", new Categories());
		return "company_admin/category/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("category") Categories category, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		category.setCompanyId(user.getCompanyId());
		
		if (categoryService.create(category)) {
			return "redirect:/company-admin/category/list";
		} else {
			return "redirect:/company-admin/category/add";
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
		
		modelMap.put("category", categoryService.findById(id));
		return "company_admin/category/edit";
	}

	@PostMapping({"edit"})
	public String edit(@ModelAttribute("category") Categories category, HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		if (categoryService.update(category)) {
			return "redirect:/company-admin/category/list";
		} else {
			return "redirect:/company-admin/category/edit";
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
		
		categoryService.delete(id);
		return "redirect:/company-admin/category/list";
	}
	
}