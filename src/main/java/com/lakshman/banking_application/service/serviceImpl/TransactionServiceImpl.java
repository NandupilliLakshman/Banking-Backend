package com.lakshman.banking_application.service.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lakshman.banking_application.dto.DepositRequest;
import com.lakshman.banking_application.dto.DiffBankTransfer;
import com.lakshman.banking_application.dto.SameBankTransfer;
import com.lakshman.banking_application.exception.ResourceNotFoundException;
import com.lakshman.banking_application.model.Customer;
import com.lakshman.banking_application.model.Transaction;
import com.lakshman.banking_application.repository.CustomerRepository;
import com.lakshman.banking_application.repository.TransactionRepository;
import com.lakshman.banking_application.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService{
	

	    @Autowired
	    private CustomerRepository customerRepository;

	    @Autowired
	    private TransactionRepository transactionRepository;

	    @Override
	    public String depositMoney(DepositRequest request) {
	        Customer customer = customerRepository.findByAccountNumber(request.getAccountNumber())
	                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
	        double newBalance = customer.getAmount() + request.getAmount();
	        customer.setAmount(newBalance);
	        customerRepository.save(customer);
	        Transaction t = new Transaction();
	        t.setAccountNumber(customer.getAccountNumber());
	        t.setAmount(request.getAmount());
	        t.setType("CREDIT");
	        t.setDateTime(LocalDateTime.now());
	        t.setDiscription("DEPOSIT");
	        transactionRepository.save(t);
	        return "Deposit successful. New Balance: " + newBalance;
	    }
	    
	    @Override
	    public String withdrawMoney(DepositRequest request) {
	        Customer customer = customerRepository.findByAccountNumber(request.getAccountNumber())
	                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
	        double newBalance = customer.getAmount() - request.getAmount();
	        customer.setAmount(newBalance);
	        customerRepository.save(customer);
	        Transaction t = new Transaction();
	        t.setAccountNumber(customer.getAccountNumber());
	        t.setAmount(request.getAmount());
	        t.setType("DEBIT");
	        t.setDateTime(LocalDateTime.now());
	        t.setDiscription("WITHDRAW");  
	        transactionRepository.save(t);
	        return "WITHDRAW successful. Current Balance: " + newBalance;
	    }
	    
	    
	    @Override
	    public String sameBankTransfer(SameBankTransfer request) {
	    	Customer customer = customerRepository.findByAccountNumber(request.getAccountNumber())
	                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
	    	Customer receiverAccount = customerRepository.findByAccountNumber(request.getRecipitentAccountNumber())
	                .orElseThrow(() -> new ResourceNotFoundException("receiver Account not found"));
	    	 double newBalance = customer.getAmount() - request.getAmount();
		        customer.setAmount(newBalance);
		        customerRepository.save(customer);
		     double receiverBalance = receiverAccount.getAmount() + request.getAmount();
		     receiverAccount.setAmount(receiverBalance);
		        customerRepository.save(receiverAccount);
		        Transaction t = new Transaction();
		        t.setAccountNumber(customer.getAccountNumber());
		        t.setAmount(request.getAmount());
		        t.setType("DEBIT");
		        t.setDateTime(LocalDateTime.now());
		        t.setDiscription("TRANSFER TO SAME BANK");
		        transactionRepository.save(t);
		        return "Transfer successful. Current Balance: " + newBalance;
	    }
	    
	    @Override
	    public String diffBankTransfer(DiffBankTransfer request) {
	    	Customer customer = customerRepository.findByAccountNumber(request.getAccountNumber())
	                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
//	    	Customer receiverAccount = customerRepository.findByAccountNumber(request.getRecipitentAccountNumber())
//	                .orElseThrow(() -> new ResourceNotFoundException("receiver Account not found"));
	    	 double newBalance = customer.getAmount() - request.getAmount();
		        customer.setAmount(newBalance);
		        customerRepository.save(customer);
//		     double receiverBalance = receiverAccount.getAmount() + request.getAmount();
//		     receiverAccount.setAmount(receiverBalance);
//		        customerRepository.save(receiverAccount);
		        Transaction t = new Transaction();
		        t.setAccountNumber(customer.getAccountNumber());
		        t.setAmount(request.getAmount());
		        t.setType("DEBIT");
		        t.setDateTime(LocalDateTime.now());
		        t.setDiscription("TRANSFER TO "+request.getRecipitentBankName()+" BANK");
		        transactionRepository.save(t);
		        return "Transfer successful. Current Balance: " + newBalance;
	    }
	    
	    @Override
	    public List<Transaction> getAllTransactions(String accountNumber) {
	    	
	    	 return transactionRepository.findByAccountNumber(accountNumber);
	    }
	    
	}



