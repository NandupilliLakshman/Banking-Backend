package com.lakshman.banking_application.service;

import java.util.List;
import java.util.Optional;
import com.lakshman.banking_application.model.Customer;

public interface CustomerService {

	public Customer createCustomer(Customer customer);
	public List<Customer> getAllCustomers() ;
	public Optional<Customer> getCustomerById(long id);
	public Customer updateCustomer(Long id , Customer customer);
	public void deleteCustomer(Long id);
	public Customer login(String email, String password) throws Exception;
}
