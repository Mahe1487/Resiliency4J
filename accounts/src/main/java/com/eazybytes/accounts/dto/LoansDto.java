package com.eazybytes.accounts.dto;

import java.util.Objects;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class LoansDto {

	@Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits")
	private String mobileNumber;

	@NotEmpty(message = "Loan Number can not be null or empty")
	@Pattern(regexp = "$|[0-9]{12}", message = "Loan number must be 12 digits")
	private String loanNumber;

	@NotEmpty(message = "Loan Type can not be null or empty")
	private String loanType;

	@Positive(message = "Total Loan amount must be greater than zero")
	private int totalLoan;

	@PositiveOrZero(message = "Amount paid should be equal to zero or greater than zero")
	private int amountPaid;

	@PositiveOrZero(message = "Outstanding amount should be equal to zero or greater than zero")
	private int outstandingAmount;

	public LoansDto() {
		super();
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getLoanNumber() {
		return loanNumber;
	}

	public void setLoanNumber(String loanNumber) {
		this.loanNumber = loanNumber;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public int getTotalLoan() {
		return totalLoan;
	}

	public void setTotalLoan(int totalLoan) {
		this.totalLoan = totalLoan;
	}

	public int getAmountPaid() {
		return amountPaid;
	}

	public void setAmountPaid(int amountPaid) {
		this.amountPaid = amountPaid;
	}

	public int getOutstandingAmount() {
		return outstandingAmount;
	}

	public void setOutstandingAmount(int outstandingAmount) {
		this.outstandingAmount = outstandingAmount;
	}

	@Override
	public int hashCode() {
		return Objects.hash(amountPaid, loanNumber, loanType, mobileNumber, outstandingAmount, totalLoan);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LoansDto other = (LoansDto) obj;
		return amountPaid == other.amountPaid && Objects.equals(loanNumber, other.loanNumber)
				&& Objects.equals(loanType, other.loanType) && Objects.equals(mobileNumber, other.mobileNumber)
				&& outstandingAmount == other.outstandingAmount && totalLoan == other.totalLoan;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("LoansDto [mobileNumber=");
		builder.append(mobileNumber);
		builder.append(", loanNumber=");
		builder.append(loanNumber);
		builder.append(", loanType=");
		builder.append(loanType);
		builder.append(", totalLoan=");
		builder.append(totalLoan);
		builder.append(", amountPaid=");
		builder.append(amountPaid);
		builder.append(", outstandingAmount=");
		builder.append(outstandingAmount);
		builder.append("]");
		return builder.toString();
	}

}