package com.eazybytes.loans.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybytes.loans.constant.LoansConstants;
import com.eazybytes.loans.dto.LoansContactInfoDto;
import com.eazybytes.loans.dto.LoansDto;
import com.eazybytes.loans.dto.ResponseDto;
import com.eazybytes.loans.service.ILoansService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@Validated
public class LoansController {
	
	private static final Logger logger = LoggerFactory.getLogger(LoansController.class);

	private ILoansService iLoansService;

	public LoansController(ILoansService iLoansService) {
		this.iLoansService = iLoansService;
	}

	@Autowired
	private Environment environment;

	@Autowired
	private LoansContactInfoDto loansContactInfoDto;

	@Value("${build.version}")
	private String buildVersion;

	@PostMapping("/create")
	public ResponseEntity<ResponseDto> createLoans(@Valid @RequestParam String mobileNumber) {

		iLoansService.createLoan(mobileNumber);

//		return new ResponseEntity<>(new ResponseDto(LoansConstants.STATUS_201,LoansConstants.MESSAGE_201), HttpStatus.CREATED);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(LoansConstants.STATUS_201, LoansConstants.MESSAGE_201));
	}

	@GetMapping("/fetch")
	public ResponseEntity<LoansDto> fetchLoansDetails(@RequestHeader("eazybank-correlation-id") String correlationId,
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		logger.debug("eazyBank-correlation-id found : {}",correlationId);
		LoansDto loansDto = iLoansService.fetchLoan(mobileNumber);
		return ResponseEntity.status(HttpStatus.OK).body(loansDto);
	}

	@PutMapping("/update")
	public ResponseEntity<ResponseDto> updateLoansDetails(@Valid @RequestBody LoansDto loansDto) {
		boolean isUpdated = iLoansService.updateLoan(loansDto);
		return ResponseEntity.status(isUpdated ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isUpdated ? LoansConstants.STATUS_200 : LoansConstants.STATUS_417,
						isUpdated ? LoansConstants.MESSAGE_200 : LoansConstants.MESSAGE_417_UPDATE));
	}

	@DeleteMapping("/delete")
	public ResponseEntity<ResponseDto> deleteLoansDetails(
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		boolean isDeleted = iLoansService.deleteLoan(mobileNumber);
		return ResponseEntity.status(isDeleted ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isDeleted ? LoansConstants.STATUS_200 : LoansConstants.STATUS_417,
						isDeleted ? LoansConstants.MESSAGE_200 : LoansConstants.MESSAGE_417_DELETE));
	}

	@GetMapping("/build-info")
	public ResponseEntity<String> getBuildInfo() {
		return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
	}

	@GetMapping("/java-version")
	public ResponseEntity<String> getJavaVersion() {
		return ResponseEntity.ok(environment.getProperty("JAVA_HOME"));
	}

	@GetMapping("/contact-info")
	public ResponseEntity<LoansContactInfoDto> getContactInfo() {
		logger.debug("Invoked loans contact-info API");
		return ResponseEntity.ok(loansContactInfoDto);
	}
}
