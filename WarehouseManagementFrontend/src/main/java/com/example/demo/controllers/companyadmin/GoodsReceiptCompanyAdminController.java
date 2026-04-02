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
import com.example.demo.entities.GoodsReceiptItems;
import com.example.demo.entities.GoodsReceipts;
import com.example.demo.entities.Inventories;
import com.example.demo.entities.Products;
import com.example.demo.entities.Users;
import com.example.demo.services.GoodsIssueService;
import com.example.demo.services.GoodsReceiptItemService;
import com.example.demo.services.GoodsReceiptService;
import com.example.demo.services.InventoryService;
import com.example.demo.services.ProductService;
import com.example.demo.services.UserService;
import com.example.demo.services.WarehouseService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"company-admin/goods-receipt"})
public class GoodsReceiptCompanyAdminController {
	
	@Autowired
	private GoodsReceiptService goodsReceiptService;

	@Autowired
	private GoodsReceiptItemService goodsReceiptItemService;

	@Autowired
	private WarehouseService warehouseService;

	@Autowired
	private ProductService productService;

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
		List<GoodsReceipts> goodsReceipts = goodsReceiptService.findByCompanyId();
		
		modelMap.put("goodsReceipts", goodsReceipts);
		return "company_admin/goods_receipt/list";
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
		
		modelMap.put("goodsReceipt", new GoodsReceipts());
		modelMap.put("warehouses", warehouseService.findByCompanyId(user.getCompanyId()));
		return "company_admin/goods_receipt/add";
	}

	@PostMapping({"add"})
	public String add(@ModelAttribute("goodsReceipt") GoodsReceipts goodsReceipt) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		
		goodsReceipt.setCompanyId(user.getCompanyId());
		goodsReceipt.setCreatedById(user.getId());
		
		if (goodsReceiptService.create(goodsReceipt)) {
			return "redirect:/company-admin/goods-receipt/list";
		} else {
			return "redirect:/company-admin/goods-receipt/add";
		}
	}
	

	@GetMapping({"details/{receiptId}"})
	public String details(@PathVariable("receiptId") Long receiptId, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		List<GoodsReceiptItems> goodsReceiptItems = goodsReceiptItemService.findByGoodsReceiptId(receiptId);

		modelMap.put("receipt", goodsReceiptService.findById(receiptId));
		modelMap.put("goodsReceiptItems", goodsReceiptItems);
		return "company_admin/goods_receipt/details";
	}

	@GetMapping({"add-item/{receiptId}/{warehouseId}"})
	public String addItem(@PathVariable("receiptId") Long receiptId, @PathVariable("warehouseId") Long warehouseId, ModelMap modelMap) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));

		GoodsReceiptItems goodsReceiptItem = new GoodsReceiptItems();
		goodsReceiptItem.setReceiptId(receiptId);

		modelMap.put("products", productService.findByCompanyId(user.getCompanyId()));
		modelMap.put("goodsReceiptItem", goodsReceiptItem);
		modelMap.put("warehouseId", warehouseId);
		return "company_admin/goods_receipt/add_item";
	}

	@PostMapping({"add-item/{warehouseId}"})
	public String addItem(@PathVariable("warehouseId") Long warehouseId, @ModelAttribute("goodsReceiptItem") GoodsReceiptItems goodsReceiptItem, RedirectAttributes redirectAttributes) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_COMPANY_ADMIN".equals(session.getAttribute("userRole"))) {
	        return "redirect:/main/access-denied";
	    }

		Users user = userService.findById((Long) session.getAttribute("userId"));
		Inventories inventory = inventoryService.findByProductIdAndWarehouseId(goodsReceiptItem.getProductId(), warehouseId);
		
		if (inventory == null) {
	        redirectAttributes.addFlashAttribute(
	                "errorMessage",
	                "Product not found in this warehouse!"
	            );
			return "redirect:/company-admin/goods-receipt/add-item/" + goodsReceiptItem.getReceiptId() + "/" + warehouseId;
		}
		
		inventory.setQuantity(inventory.getQuantity() + goodsReceiptItem.getQuantity());
		inventory.setLastUpdated(null);
		
		if (inventoryService.update(inventory)) {
			if (goodsReceiptItemService.create(goodsReceiptItem)) {
				return "redirect:/company-admin/goods-receipt/details/" + goodsReceiptItem.getReceiptId();
			} else {
		        redirectAttributes.addFlashAttribute(
		                "errorMessage",
		                "Fail to create good receipt item!"
		            );
				return "redirect:/company-admin/goods-receipt/add-item/" + goodsReceiptItem.getReceiptId() + "/" + warehouseId;
			}
		} else {redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Fail to update inventory!"
            );
		return "redirect:/company-admin/goods-receipt/add-item/" + goodsReceiptItem.getReceiptId() + "/" + warehouseId;
		}
	}

}
