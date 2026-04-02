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
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;
import com.example.demo.services.CategoryService;
import com.example.demo.services.ProductService;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"company-admin/product"})
public class ProductCompanyAdminController {

	@Autowired
	private ProductService productService;

	@Autowired
	private CategoryService categoryService;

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
		List<Products> products = productService.findByCompanyId(user.getCompanyId());
		
		modelMap.put("categories", categoryService.findByCompanyId(user.getCompanyId()));
		modelMap.put("product", new Products());
		modelMap.put("products", products);
		return "company_admin/product/list";
	}

	@PostMapping({"filter"})
	public String filter(@ModelAttribute("product") Products product, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		if (product.getCategoryId() == -1) {
			product.setCategoryId(null);
		}

		Users user = userService.findById((Long) session.getAttribute("userId"));
		List<Products> products = productService.filter(product);


		if (product.getCategoryId() == null) {
			product.setCategoryId((long) -1);
		}
		modelMap.put("categories", categoryService.findByCompanyId(user.getCompanyId()));
		modelMap.put("product", product);
		modelMap.put("products", products);
		return "company_admin/product/list";
	}

	@GetMapping({"add"})
	public String add(ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		modelMap.put("product", new Products());
		modelMap.put("categories", categoryService.findByCompanyId(user.getCompanyId()));
		return "company_admin/product/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("product") Products product) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		product.setCompanyId(user.getCompanyId());
		
		if (productService.create(product)) {
			return "redirect:/company-admin/product/list";
		} else {
			return "redirect:/company-admin/product/add";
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

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		modelMap.put("product", productService.findById(id));
		modelMap.put("categories", categoryService.findByCompanyId(user.getCompanyId()));
		return "company_admin/product/edit";
	}

	@PostMapping({"edit"})
	public String edit(@ModelAttribute("product") Products product) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }
		
		if (productService.update(product)) {
			return "redirect:/company-admin/product/list";
		} else {
			return "redirect:/company-admin/product/edit";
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
		
		productService.delete(id);
		return "redirect:/company-admin/product/list";
	}
	
}