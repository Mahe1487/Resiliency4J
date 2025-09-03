package com.eazybytes.accounts.controller;

import java.util.concurrent.TimeoutException;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybytes.accounts.constant.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsContactInfoDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountsService;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@Validated
public class AccountsController {
	
	private static final Logger logger = LoggerFactory.getLogger(AccountsController.class);

	private final IAccountsService iAccountsService;
	
	@Autowired
	private Environment environment;

	@Autowired
	private AccountsContactInfoDto accountsContactInfoDto;
	
	@Value("${build.version}")
	private String buildVersion;

	public AccountsController(IAccountsService iAccountsService) {
		this.iAccountsService = iAccountsService;
	}

	@PostMapping("/create")
	public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {

		iAccountsService.createAccount(customerDto);

//		return new ResponseEntity<>(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201), HttpStatus.CREATED);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201));
	}

	@GetMapping("/fetch")
	public ResponseEntity<CustomerDto> fetchAccountDetails(
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		CustomerDto customerDto = iAccountsService.fetchAccount(mobileNumber);
		return ResponseEntity.status(HttpStatus.OK).body(customerDto);
	}

	@PutMapping("/update")
	public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto) {
		boolean isUpdated = iAccountsService.updateAccount(customerDto);
		return ResponseEntity.status(isUpdated ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isUpdated ? AccountsConstants.STATUS_200 : AccountsConstants.STATUS_417,
						isUpdated ? AccountsConstants.MESSAGE_200 : AccountsConstants.MESSAGE_417_UPDATE));
	}

	@DeleteMapping("/delete")
	public ResponseEntity<ResponseDto> deleteAccountDetails(
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		boolean isDeleted = iAccountsService.deleteAccount(mobileNumber);
		return ResponseEntity.status(isDeleted ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isDeleted ? AccountsConstants.STATUS_200 : AccountsConstants.STATUS_417,
						isDeleted ? AccountsConstants.MESSAGE_200 : AccountsConstants.MESSAGE_417_DELETE));
	}

	@Retry(name="getBuildInfo",fallbackMethod = "getBuildInfoFallBack")
	@GetMapping("/build-info")
	public ResponseEntity<String> getBuildInfo() {
		logger.debug("getBuildInfo() method invoked.");
		return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
	}
	
	@RateLimiter(name="getJavaVersion", fallbackMethod = "getJavaVersionFallback")
	@GetMapping("/java-version")
	public ResponseEntity<String> getJavaVersion(){
		return ResponseEntity.ok(environment.getProperty("JAVA_HOME"));
	}
	
	@GetMapping("/contact-info")
	public ResponseEntity<AccountsContactInfoDto> getContactInfo(){
		return ResponseEntity.ok(accountsContactInfoDto);
	}
	
	private ResponseEntity<String> getBuildInfoFallBack(Throwable throwable) {
		logger.debug("getBuildInfoFallBack() method invoked.");
		return ResponseEntity.status(HttpStatus.OK).body("0.9");
	}
	
	private ResponseEntity<String> getJavaVersionFallback(Throwable throwable){
		return ResponseEntity.ok("JAVA 21");
	}
}
