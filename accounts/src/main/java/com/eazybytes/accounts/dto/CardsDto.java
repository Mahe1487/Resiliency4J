package com.eazybytes.accounts.dto;

import java.util.Objects;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class CardsDto {

	@Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits")
	private String mobileNumber;

	@NotEmpty(message = "card Number can not be null or empty")
	@Pattern(regexp = "$|[0-9]{12}", message = "card number must be 12 digits")
	private String cardNumber;

	@NotEmpty(message = "card Type can not be null or empty")
	private String cardType;

	@Positive(message = "Total card amount must be greater than zero")
	private int totalLimit;

	@PositiveOrZero(message = "Amount paid should be equal to zero or greater than zero")
	private int amountUsed;

	@PositiveOrZero(message = "Outstanding amount should be equal to zero or greater than zero")
	private int availableAmount;

	public CardsDto() {
		super();
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public int getTotalLimit() {
		return totalLimit;
	}

	public void setTotalLimit(int totalLimit) {
		this.totalLimit = totalLimit;
	}

	public int getAmountUsed() {
		return amountUsed;
	}

	public void setAmountUsed(int amountUsed) {
		this.amountUsed = amountUsed;
	}

	public int getAvailableAmount() {
		return availableAmount;
	}

	public void setAvailableAmount(int availableAmount) {
		this.availableAmount = availableAmount;
	}

	@Override
	public int hashCode() {
		return Objects.hash(amountUsed, availableAmount, cardNumber, cardType, mobileNumber, totalLimit);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CardsDto other = (CardsDto) obj;
		return amountUsed == other.amountUsed && availableAmount == other.availableAmount
				&& Objects.equals(cardNumber, other.cardNumber) && Objects.equals(cardType, other.cardType)
				&& Objects.equals(mobileNumber, other.mobileNumber) && totalLimit == other.totalLimit;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CardsDto [mobileNumber=");
		builder.append(mobileNumber);
		builder.append(", cardNumber=");
		builder.append(cardNumber);
		builder.append(", cardType=");
		builder.append(cardType);
		builder.append(", totalLimit=");
		builder.append(totalLimit);
		builder.append(", amountUsed=");
		builder.append(amountUsed);
		builder.append(", availableAmount=");
		builder.append(availableAmount);
		builder.append("]");
		return builder.toString();
	}

}