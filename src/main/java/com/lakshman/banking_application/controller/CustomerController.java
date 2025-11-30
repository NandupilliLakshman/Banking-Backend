package com.lakshman.banking_application.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lakshman.banking_application.dto.LoginRequest;
import com.lakshman.banking_application.model.Customer;
import com.lakshman.banking_application.service.CustomerService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:3000/", allowCredentials = "true")
public class CustomerController {
	
	@Autowired 
	private CustomerService  customerService;
	
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomers() {
		List<Customer> customers = customerService.getAllCustomers();
		return ResponseEntity.ok(customers);
	}
	
	@GetMapping("/{id}")	
	public ResponseEntity<Customer> getCustomerById(@PathVariable long id) {
		Optional<Customer> customer = customerService.getCustomerById(id);
		if(customer.isPresent()) {
			return ResponseEntity.ok(customer.get());
		}else {
			return ResponseEntity.notFound().build();
		}	
	}
	
	@PostMapping
	public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
		Customer savedCustomer = customerService.createCustomer(customer);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @Valid @RequestBody Customer customer){
		Customer upadatedCustomer = customerService.updateCustomer(id, customer);
		return ResponseEntity.ok(upadatedCustomer);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteCustomer(@PathVariable Long id ){
		customerService.deleteCustomer(id);
		return ResponseEntity.ok("Customer Deleted Sucessfully with this ID :"+id);
	}
	
	 @PostMapping("/login")
	    public ResponseEntity<?> loginCustomer(
	            @RequestBody LoginRequest loginRequest,
	            HttpSession session) {
	        try {
	            Customer customer = customerService.login(
	                    loginRequest.getEmail(),
	                    loginRequest.getPassword()
	            );
	            session.setAttribute("loggedInCustomer", customer);
	            return ResponseEntity.ok(customer);
	        } catch (Exception e) {
	            return ResponseEntity.status(401).body(e.getMessage());
	        }
	    }
	 
	 @GetMapping("/dashboard")
	    public ResponseEntity<?> getDashboard(HttpSession session) {
	        Customer loggedInCustomer = (Customer) session.getAttribute("loggedInCustomer");
	        if (loggedInCustomer == null) {
	            return ResponseEntity.status(401).body("⚠️ Please login first");
	        }
	        Map<String, Object> dashboardData = new HashMap<>();
	        dashboardData.put("name", loggedInCustomer.getName());
	        dashboardData.put("email", loggedInCustomer.getEmail());
	        dashboardData.put("accountNumber", loggedInCustomer.getAccountNumber());
	        dashboardData.put("accountType", loggedInCustomer.getAccountType());
	        dashboardData.put("amount",loggedInCustomer.getAmount() ); 
	        dashboardData.put("createdOn", loggedInCustomer.getCreatedOn());
	        return ResponseEntity.ok(dashboardData);
	    }
	 
	 @GetMapping("/profile")
	    public ResponseEntity<?> getProfile(HttpSession session) {
	        Customer loggedInCustomer = (Customer) session.getAttribute("loggedInCustomer");
	        if (loggedInCustomer == null) {
	            return ResponseEntity.status(401).body("⚠️ Please login first");
	        }
	        Map<String, Object> dashboardData = new HashMap<>();
	        dashboardData.put("name", loggedInCustomer.getName());
	        dashboardData.put("phone", loggedInCustomer.getPhone());
	        dashboardData.put("email", loggedInCustomer.getEmail());
	        dashboardData.put("address", loggedInCustomer.getAddress());
	        dashboardData.put("aadharNumber",loggedInCustomer.getAadharNumber() ); 
	        dashboardData.put("dateOfBirth", loggedInCustomer.getDateOfBirth());
	        dashboardData.put("gender", loggedInCustomer.getGender());
	        dashboardData.put("maritalStatus", loggedInCustomer.getMaritalStatus());
	        dashboardData.put("fatherName", loggedInCustomer.getFatherName());
	        dashboardData.put("occupation", loggedInCustomer.getOccupation());
	        dashboardData.put("nationality", loggedInCustomer.getNationality());
	        dashboardData.put("accountType", loggedInCustomer.getAccountType());
	        dashboardData.put("amount", loggedInCustomer.getAmount());
	        dashboardData.put("accountNumber", loggedInCustomer.getAccountNumber());
	        dashboardData.put("createdOn", loggedInCustomer.getCreatedOn());
	        return ResponseEntity.ok(dashboardData);
	    }
}
