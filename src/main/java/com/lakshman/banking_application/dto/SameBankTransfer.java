package com.lakshman.banking_application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
 public class SameBankTransfer {
	private String accountNumber;
	private String recipitentAccountNumber;
	private String recipitentName;
    private double amount;
}
