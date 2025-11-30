package com.lakshman.banking_application.dto;

import lombok.Data;

@Data
public class DepositRequest {
	private String accountNumber;
    private double amount;
}
