package com.example.demo.controllers.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entities.LoginResult;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping({"main", "", "/"})
public class MainController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private HttpSession session;

	@GetMapping({"introduction", "", "/"})
	public String introduction() {
		return "main/introduction";
	}

	@GetMapping({"login"})
	public String login() {
		return "main/login";
	}

	@PostMapping({"login"})
	public String login(@RequestParam("username") String username, @RequestParam("password") String password) {
		LoginResult loginResult = userService.login(username, password);
		if (loginResult == null || !loginResult.isSuccess()) {
			return "redirect:/main/login";
		}
		session.setAttribute("userId", loginResult.getUserId());
		session.setAttribute("userRole", loginResult.getRole());
		return "main/dashboard";
	}

	@GetMapping({"dashboard"})
	public String dashboard(HttpSession session) {
		if (session.getAttribute("userId") == null) {
	        return "redirect:/main/login";
	    }
	    return "main/dashboard";
	}

	@GetMapping({"logout"})
	public String logout(HttpSession session) {
		userService.logout();
	    session.invalidate();
		return "redirect:/main/login";
	}

	@GetMapping({"access-denied"})
	public String accessDenied() {
		return "main/access-denied";
	}
	
}