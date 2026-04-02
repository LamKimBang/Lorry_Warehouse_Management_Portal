package com.example.demo.controllers.portaladmin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"super-admin/company"})
public class CompanyAdminController {

	@GetMapping({"list"})
	public String list(HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }

		if (!"ROLE_PORTAL_ADMIN".equals(session.getAttribute("roleId"))) {
	        return "redirect:/main/access-denied";
	    }
		
		return "super_admin/company/list";
	}

}
