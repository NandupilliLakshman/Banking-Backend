package com.lakshman.banking_application.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lakshman.banking_application.dto.DepositRequest;
import com.lakshman.banking_application.dto.DiffBankTransfer;
import com.lakshman.banking_application.dto.SameBankTransfer;
import com.lakshman.banking_application.model.Customer;
import com.lakshman.banking_application.model.Transaction;
import com.lakshman.banking_application.service.TransactionService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<String> deposit(@RequestBody DepositRequest request) {
        String response = transactionService.depositMoney(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/withdraw")
    public ResponseEntity<String> withdrawMoney(@RequestBody DepositRequest request) {
        String response = transactionService.withdrawMoney(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/samebanktransfer")
    public ResponseEntity<String> sameBankTransfer(@RequestBody SameBankTransfer request) {
        String response = transactionService.sameBankTransfer(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/diffbanktransfer")
    public ResponseEntity<String> diffBankTransfer(@RequestBody DiffBankTransfer request) {
        String response = transactionService.diffBankTransfer(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<?> transactions(HttpSession session) {
        Customer loggedInCustomer = (Customer) session.getAttribute("loggedInCustomer");
        if (loggedInCustomer == null) {
            return ResponseEntity.status(401).body("⚠️ Please login first");
        }
        String accountNumber = loggedInCustomer.getAccountNumber();
        List<Transaction> transaction = transactionService.getAllTransactions(accountNumber);
        return ResponseEntity.ok(transaction);
    }
}