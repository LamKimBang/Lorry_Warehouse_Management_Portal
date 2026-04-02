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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entities.GoodsIssueItems;
import com.example.demo.entities.GoodsIssues;
import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;
import com.example.demo.entities.Warehouses;
import com.example.demo.services.GoodsIssueItemService;
import com.example.demo.services.GoodsIssueService;
import com.example.demo.services.InventoryService;
import com.example.demo.services.ProductService;
import com.example.demo.services.UserService;
import com.example.demo.services.WarehouseService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"company-admin/goods-issue"})
public class GoodsIssueCompanyAdminController {
	
	@Autowired
	private GoodsIssueService goodsIssueService;

	@Autowired
	private GoodsIssueItemService goodsIssueItemService;
	
	@Autowired
	private ProductService productService;

	@Autowired
	private WarehouseService warehouseService;

	@Autowired
	private InventoryService inventoryService;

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
		List<GoodsIssues> goodsIssues = goodsIssueService.findByCompanyId();
		
		modelMap.put("goodsIssues", goodsIssues);
		return "company_admin/goods_issue/list";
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
		
		modelMap.put("goodsIssue", new GoodsIssues());
		modelMap.put("warehouses", warehouseService.findByCompanyId(user.getCompanyId()));
		return "company_admin/goods_issue/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("goodsIssue") GoodsIssues goodsIssue) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		goodsIssue.setCompanyId(user.getCompanyId());
		goodsIssue.setCreatedById(user.getId());
		
		if (goodsIssueService.create(goodsIssue)) {
			return "redirect:/company-admin/goods-issue/list";
		} else {
			return "redirect:/company-admin/goods-issue/add";
		}
	}

	@GetMapping({"details/{issueId}"})
	public String details(@PathVariable("issueId") Long issueId, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		List<GoodsIssueItems> goodsIssueItems = goodsIssueItemService.findByGoodsIssueId(issueId);
		
		modelMap.put("issue", goodsIssueService.findById(issueId));
		modelMap.put("goodsIssueItems", goodsIssueItems);
		return "company_admin/goods_issue/details";
	}

	@GetMapping({"add-item/{issueId}/{warehouseId}"})
	public String addItem(@PathVariable("issueId") Long issueId, @PathVariable("warehouseId") Long warehouseId, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));

		GoodsIssueItems goodsIssueItem = new GoodsIssueItems();
		goodsIssueItem.setIssueId(issueId);

		modelMap.put("products", productService.findByCompanyId(user.getCompanyId()));
		modelMap.put("goodsIssueItem", goodsIssueItem);
		modelMap.put("warehouseId", warehouseId);
		return "company_admin/goods_issue/add_item";
	}

	@PostMapping({"add-item/{warehouseId}"})
	public String addItem(@PathVariable("warehouseId") Long warehouseId, @ModelAttribute("goodsIssueItem") GoodsIssueItems goodsIssueItem, RedirectAttributes redirectAttributes) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		Inventories inventory = inventoryService.findByProductIdAndWarehouseId(goodsIssueItem.getProductId(), warehouseId);
		
		if (inventory == null) {
	        redirectAttributes.addFlashAttribute(
	                "errorMessage",
	                "Product not found in this warehouse!"
	            );
			return "redirect:/company-admin/goods-issue/add-item/" + goodsIssueItem.getIssueId() + "/" + warehouseId;
		}
		
		if (inventory.getQuantity() < goodsIssueItem.getQuantity()) {
	        redirectAttributes.addFlashAttribute(
	                "errorMessage",
	                "Not enough stock in warehouse!"
	            );
			return "redirect:/company-admin/goods-issue/add-item/" + goodsIssueItem.getIssueId() + "/" + warehouseId;
		}
		
		inventory.setQuantity(inventory.getQuantity() - goodsIssueItem.getQuantity());
		inventory.setLastUpdated(null);
		
		if (inventoryService.update(inventory)) {
			if (goodsIssueItemService.create(goodsIssueItem)) {
				return "redirect:/company-admin/goods-issue/details/" + goodsIssueItem.getIssueId();
			} else {
		        redirectAttributes.addFlashAttribute(
		                "errorMessage",
		                "Fail to create good issue item!"
		            );
				return "redirect:/company-admin/goods-issue/add-item/" + goodsIssueItem.getIssueId() + "/" + warehouseId;
			}
		} else {redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Fail to update inventory!"
            );
		return "redirect:/company-admin/goods-issue/add-item/" + goodsIssueItem.getIssueId() + "/" + warehouseId;
		}
	}

}
