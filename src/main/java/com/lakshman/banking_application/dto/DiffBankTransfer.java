package com.lakshman.banking_application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiffBankTransfer {

	private String accountNumber;
	private String recipitentAccountNumber;
	private String recipitentBankName;
    private double amount;
}
