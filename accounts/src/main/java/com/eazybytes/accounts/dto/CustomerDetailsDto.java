package com.eazybytes.accounts.dto;

public class CustomerDetailsDto {

	private CustomerDto customerDto;

	private CardsDto cardsDto = null;

	private LoansDto loansDto = null;

	public CustomerDetailsDto() {
		super();
	}

	public CustomerDetailsDto(CustomerDto customerDto, CardsDto cardsDto, LoansDto loansDto) {
		super();
		this.customerDto = customerDto;
		this.cardsDto = cardsDto;
		this.loansDto = loansDto;
	}

	public CustomerDto getCustomerDto() {
		return customerDto;
	}

	public void setCustomerDto(CustomerDto customerDto) {
		this.customerDto = customerDto;
	}

	public CardsDto getCardsDto() {
		return cardsDto;
	}

	public void setCardsDto(CardsDto cardsDto) {
		this.cardsDto = cardsDto;
	}

	public LoansDto getLoansDto() {
		return loansDto;
	}

	public void setLoansDto(LoansDto loansDto) {
		this.loansDto = loansDto;
	}

	@Override
	public String toString() {
		return "CustomerDetailsDto [customerDto=" + customerDto + ", cardsDto=" + cardsDto + ", loansDto=" + loansDto
				+ "]";
	}

}
