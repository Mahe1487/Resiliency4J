package com.eazybytes.cards.service.impl;

import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.eazybytes.cards.constant.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entity.Cards;
import com.eazybytes.cards.exception.CardAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.Cardsmapper;
import com.eazybytes.cards.repository.CardsRepository;
import com.eazybytes.cards.service.ICardsService;

@Service
public class CardsServiceImpl implements ICardsService {

	private CardsRepository cardsRepository;

	CardsServiceImpl(CardsRepository cardsRepository) {
		this.cardsRepository = cardsRepository;
	}

	@Override
	public void createCard(String mobileNumber) {

		Optional<Cards> optionalCustomer = cardsRepository.findByMobileNumber(mobileNumber);
		if (optionalCustomer.isPresent()) {
			throw new CardAlreadyExistsException(
					"Cards already registred with given mobile number :: " + mobileNumber);
		}
		cardsRepository.save(createNewCard(mobileNumber));
	}
	
	private Cards createNewCard(String mobileNumber) {
		Cards Cards = new Cards();
		Long randomCardNumber = 1_000_000_000_00L + new Random().nextInt(9_000_000_00);
		Cards.setMobileNumber(mobileNumber);
		Cards.setCardNumber(randomCardNumber.toString());
		Cards.setCardType(CardsConstants.CREDIT_CARD);
		Cards.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
		Cards.setAmountUsed(0);
		Cards.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
		
		return Cards;
	}


	@Override
	public CardsDto fetchCard(String mobileNumber) {

		Cards Cards = cardsRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Cards", "mobileNumber", mobileNumber));

		return Cardsmapper.mapToCardsDto(Cards, new CardsDto());
	}

	@Override
	public boolean updateCard(CardsDto CardsDto) {
		boolean isUpdated = false;

		if (!ObjectUtils.isEmpty(CardsDto)) {
			Cards Cards = cardsRepository.findByCardNumber(CardsDto.getCardNumber())
					.orElseThrow(() -> new ResourceNotFoundException("Cards", "Card Number", CardsDto.getCardNumber()));

			Cardsmapper.mapToCards(CardsDto, Cards);
			cardsRepository.save(Cards);
			isUpdated = true;
		}

		return isUpdated;
	}

	@Override
	public boolean deleteCard(String mobileNumber) {

		Cards Cards = cardsRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Cards", "Mobile Number", mobileNumber));

		cardsRepository.deleteById(Cards.getCardId());

		return true;
	}

}
