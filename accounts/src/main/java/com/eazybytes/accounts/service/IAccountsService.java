package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountsService {

	void createAccount(CustomerDto customerdto);

	CustomerDto fetchAccount(String mobileNumber);

	boolean updateAccount(CustomerDto customerdto);

	boolean deleteAccount(String mobileNumber);
}
