package com.eazybytes.loans.service.impl;

import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.eazybytes.loans.constant.LoansConstants;
import com.eazybytes.loans.dto.LoansDto;
import com.eazybytes.loans.entity.Loans;
import com.eazybytes.loans.exception.LoanAlreadyExistsException;
import com.eazybytes.loans.exception.ResourceNotFoundException;
import com.eazybytes.loans.mapper.Loansmapper;
import com.eazybytes.loans.repository.LoansRepository;
import com.eazybytes.loans.service.ILoansService;

@Service
public class LoansServiceImpl implements ILoansService {

	private LoansRepository loansRepository;

	LoansServiceImpl(LoansRepository loansRepository) {
		this.loansRepository = loansRepository;
	}

	@Override
	public void createLoan(String mobileNumber) {

		Optional<Loans> optionalCustomer = loansRepository.findByMobileNumber(mobileNumber);
		if (optionalCustomer.isPresent()) {
			throw new LoanAlreadyExistsException(
					"Loans already registred with given mobile number :: " + mobileNumber);
		}
		loansRepository.save(createNewLoan(mobileNumber));
	}
	
	private Loans createNewLoan(String mobileNumber) {
		Loans loans = new Loans();
		Long randomLoanNumber = 1_000_000_000_00L + new Random().nextInt(9_000_000_00);
		loans.setMobileNumber(mobileNumber);
		loans.setLoanNumber(randomLoanNumber.toString());
		loans.setLoanType(LoansConstants.HOME_LOAN);
		loans.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
		loans.setAmountPaid(0);
		loans.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
		
		return loans;
	}


	@Override
	public LoansDto fetchLoan(String mobileNumber) {

		Loans loans = loansRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Loans", "mobileNumber", mobileNumber));

		return Loansmapper.mapToLoansDto(loans, new LoansDto());
	}

	@Override
	public boolean updateLoan(LoansDto LoansDto) {
		boolean isUpdated = false;

		if (!ObjectUtils.isEmpty(LoansDto)) {
			Loans loans = loansRepository.findByLoanNumber(LoansDto.getLoanNumber())
					.orElseThrow(() -> new ResourceNotFoundException("Loans", "Loan Number", LoansDto.getLoanNumber()));

			Loansmapper.mapToLoans(LoansDto, loans);
			loansRepository.save(loans);
			isUpdated = true;
		}

		return isUpdated;
	}

	@Override
	public boolean deleteLoan(String mobileNumber) {

		Loans loans = loansRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Loans", "Mobile Number", mobileNumber));

		loansRepository.deleteById(loans.getLoanId());

		return true;
	}

}
