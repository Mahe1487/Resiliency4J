package com.eazybytes.accounts.dto;

import java.util.Objects;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CustomerDto {

	@NotEmpty(message = "Name can not be null or empty")
	@Size(min = 5, max = 30, message = "the length of the name should be between 5 and 30")
	private String name;

	@NotEmpty(message = "E-mail can not be null or empty")
	@Email(message = "E-mail address should be valid value")
	private String email;

	@Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits")
	private String mobileNumber;

	private AccountsDto accountsDto;

	public CustomerDto() {
		super();
	}

	public CustomerDto(String name, String email, String mobileNumber, AccountsDto accountsDto) {
		super();
		this.name = name;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.accountsDto = accountsDto;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public AccountsDto getAccountsDto() {
		return accountsDto;
	}

	public void setAccountsDto(AccountsDto accountsDto) {
		this.accountsDto = accountsDto;
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountsDto, email, mobileNumber, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CustomerDto other = (CustomerDto) obj;
		return Objects.equals(accountsDto, other.accountsDto) && Objects.equals(email, other.email)
				&& Objects.equals(mobileNumber, other.mobileNumber) && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("CustomerDto [name=");
		builder.append(name);
		builder.append(", email=");
		builder.append(email);
		builder.append(", mobileNumber=");
		builder.append(mobileNumber);
		builder.append(", accountsDto=");
		builder.append(accountsDto);
		builder.append("]");
		return builder.toString();
	}

}
