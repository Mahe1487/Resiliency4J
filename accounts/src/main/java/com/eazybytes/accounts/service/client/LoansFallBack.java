package com.eazybytes.accounts.service.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.eazybytes.accounts.dto.LoansDto;

@Component
public class LoansFallBack implements LoansFeignClient {

	@Override
	public ResponseEntity<LoansDto> fetchLoansDetails(String correlationId, String mobileNumber) {
		System.out.println("LoansFallBack");
		return null;
	}

}
