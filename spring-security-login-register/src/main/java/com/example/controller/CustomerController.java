package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Customer;
import com.example.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @Autowired private AuthenticationManager authManager;
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Customer c) {
    	
    	UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(c.getEmail(), c.getPwd());
    	Authentication authentication = authManager.authenticate(token);
    	
    	boolean status = authentication.isAuthenticated();
    	
    	if(status) {
    		return new ResponseEntity<String>("Welcome", HttpStatus.OK);
    	}else
    	{
    		return new ResponseEntity<String>("Failed", HttpStatus.BAD_REQUEST);
    	}
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerCustomer(@RequestBody Customer customer) {
        boolean status = customerService.saveCustomer(customer);
        if (status) {
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
