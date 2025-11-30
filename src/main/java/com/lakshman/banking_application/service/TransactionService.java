package com.lakshman.banking_application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lakshman.banking_application.dto.DepositRequest;
import com.lakshman.banking_application.dto.DiffBankTransfer;
import com.lakshman.banking_application.dto.SameBankTransfer;
import com.lakshman.banking_application.model.Transaction;

public interface TransactionService  {
    public String depositMoney(DepositRequest request);
    public String withdrawMoney(DepositRequest request);
    public String sameBankTransfer(SameBankTransfer request);
    public String diffBankTransfer(DiffBankTransfer request);
    public List<Transaction> getAllTransactions(String accountNumber);
    
}