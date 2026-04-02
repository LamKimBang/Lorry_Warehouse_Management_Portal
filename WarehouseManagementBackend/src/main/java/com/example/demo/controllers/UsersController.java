package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CompaniesDTO;
import com.example.demo.dtos.LoginRequest;
import com.example.demo.dtos.LoginResult;
import com.example.demo.dtos.UsersDTO;
import com.example.demo.services.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController()
@RequestMapping("wms_sem4/users")
public class UsersController {
	
	@Autowired
	private UserService userService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@GetMapping(value = "find-by-id/{id}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<UsersDTO> findById(@PathVariable("id") Long id) {
		try {
			return new ResponseEntity<UsersDTO>(userService.findById(id), HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace();
			return new ResponseEntity<UsersDTO>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping(value = "find-by-username/{username}", produces = MimeTypeUtils.APPLICATION_JSON_VALUE)
	public ResponseEntity<UsersDTO> findById(@PathVariable("username") String username) {
		try {
			return new ResponseEntity<UsersDTO>(userService.findByUsername(username), HttpStatus.OK);
		} catch(Exception e) {
			return new ResponseEntity<UsersDTO>(HttpStatus.BAD_REQUEST);
		}
	}
	@PostMapping("login")
    public ResponseEntity<LoginResult> login(@RequestBody LoginRequest request, HttpServletRequest httpRequest) {

        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );
        
        SecurityContextHolder.getContext().setAuthentication(auth);

        UsersDTO userDTO = userService.findByUsername(request.getUsername());

        HttpSession session = httpRequest.getSession(true);
        session.setAttribute("userId", userDTO.getId());
        session.setAttribute("roleId", userDTO.getRoleId());

        if (userDTO.getCompanyId() != null) {
            session.setAttribute("companyId", userDTO.getCompanyId());
        }

        return new ResponseEntity<LoginResult>(
            new LoginResult(true, userDTO.getId(), userDTO.getRoleName()), HttpStatus.OK
        );
    }

}
