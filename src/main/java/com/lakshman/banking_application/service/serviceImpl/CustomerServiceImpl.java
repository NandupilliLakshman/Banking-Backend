package com.lakshman.banking_application.service.serviceImpl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lakshman.banking_application.exception.ResourceNotFoundException;
import com.lakshman.banking_application.model.Customer;
import com.lakshman.banking_application.repository.CustomerRepository;
import com.lakshman.banking_application.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{
	@Autowired
	private CustomerRepository  customerRepo;
	
	@Autowired
	private EmailServicepImpl emailService;
	
//	@Override
//	public Customer createCustomer(Customer customer) {
//		return customerRepo.save(customer);
//	}
	
	private static final long ACCOUNT_START_NUMBER = 100000000001L; // starting 12-digit number

    @Override
    public Customer createCustomer(Customer customer) {
        // First, save customer to generate ID
        Customer savedCustomer = customerRepo.save(customer);

        // Generate 12-digit account number using ID
        String accountNumber = String.valueOf(ACCOUNT_START_NUMBER + savedCustomer.getId() - 1);
        savedCustomer.setAccountNumber(accountNumber);
       

        // Step 4: Send Welcome Email
        emailService.sendCustomerWelcomeMail(
        		savedCustomer.getEmail(),
        		savedCustomer.getPassword(),
        		savedCustomer.getName(),
        		savedCustomer.getAccountNumber()
        		
        );

        // Save again to persist account number
        return customerRepo.save(savedCustomer);
    }
	
	@Override
	public List<Customer> getAllCustomers() {
		return customerRepo.findAll();
	}
	
	@Override
	public Optional<Customer> getCustomerById(long id) {
		return customerRepo.findById(id);
	}
	
	@Override
	public Customer updateCustomer(Long id, Customer customer) {
		Customer existingCustomer = customerRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer not found with this id : "+id));
		
		existingCustomer.setName(customer.getName());
		existingCustomer.setEmail(customer.getEmail());
		existingCustomer.setPhone(customer.getPhone());
		existingCustomer.setAddress(customer.getAddress());
		
		return customerRepo.save(existingCustomer);
	}
	
	@Override
	public void deleteCustomer(Long id) {
		Customer existingCustomer = customerRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer Not Found with ID :"+id));
		customerRepo.delete(existingCustomer);
	}
	
	 @Override
	    public Customer login(String email, String password) throws Exception {
	        Optional<Customer> optionalCustomer = customerRepo.findByEmail(email);

	        if (optionalCustomer.isPresent()) {
	            Customer customer = optionalCustomer.get();
	            if (customer.getPassword().equals(password)) {
	                customer.setPassword(null); // remove password before returning
	                return customer;
	            } else {
	                throw new Exception("Invalid email or password");
	            }
	        } else {
	            throw new Exception("Invalid email or password");
	        }
	    }
}
