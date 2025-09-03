package com.eazybytes.accounts.dto;

import java.util.Objects;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

public class AccountsDto {

	@NotEmpty(message = "Account Number can not be null or empty")
	@Pattern(regexp = "$|[0-9]{10}", message = "Account number must be 10 digits")
	private Long accountNumber;

	@NotEmpty(message = "Account Type can not be null or empty")
	private String accountType;

	@NotEmpty(message = "Branch address can not be null or empty")
	private String branchAddress;

	public AccountsDto() {
		super();
	}

	public AccountsDto(Long accountNumber, String accountType, String branchAddress) {
		super();
		this.accountNumber = accountNumber;
		this.accountType = accountType;
		this.branchAddress = branchAddress;
	}

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getBranchAddress() {
		return branchAddress;
	}

	public void setBranchAddress(String branchAddress) {
		this.branchAddress = branchAddress;
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNumber, accountType, branchAddress);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AccountsDto other = (AccountsDto) obj;
		return Objects.equals(accountNumber, other.accountNumber) && Objects.equals(accountType, other.accountType)
				&& Objects.equals(branchAddress, other.branchAddress);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("AccountsDto [accountNumber=");
		builder.append(accountNumber);
		builder.append(", accountType=");
		builder.append(accountType);
		builder.append(", branchAddress=");
		builder.append(branchAddress);
		builder.append("]");
		return builder.toString();
	}

}
