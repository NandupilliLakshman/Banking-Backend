package com.lakshman.banking_application.service;

import com.lakshman.banking_application.model.Customer;

public interface EmailService {
	public Customer sendCustomerWelcomeMail(String toEmail,String password, String customerName, String accountNumber);
}
