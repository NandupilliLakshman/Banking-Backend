package com.lakshman.banking_application.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lakshman.banking_application.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
	Optional<Customer> findByEmail(String email);
	Optional<Customer> findByAccountNumber(String accountNumber);
}
