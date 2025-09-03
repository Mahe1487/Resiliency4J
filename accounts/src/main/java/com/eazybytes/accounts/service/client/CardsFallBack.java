package com.eazybytes.accounts.service.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.eazybytes.accounts.dto.CardsDto;

@Component
public class CardsFallBack implements CardsFeignClient {

	@Override
	public ResponseEntity<CardsDto> fetchCardsDetails(String correlationId, String mobileNumber) {
		System.out.println("CardsFallBack");
		return null;
	}

}
