package com.eazybytes.cards.controller;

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

import com.eazybytes.cards.constant.CardsConstants;
import com.eazybytes.cards.dto.CardsContactInfoDto;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.dto.ResponseDto;
import com.eazybytes.cards.service.ICardsService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@Validated
public class CardsController {

	private static final Logger logger = LoggerFactory.getLogger(CardsController.class);

	private ICardsService iCardsService;

	public CardsController(ICardsService iCardsService) {
		this.iCardsService = iCardsService;
	}

	@Autowired
	private Environment environment;

	@Autowired
	private CardsContactInfoDto cardsContactInfoDto;

	@Value("${build.version}")
	private String buildVersion;

	@PostMapping("/create")
	public ResponseEntity<ResponseDto> createCards(@Valid @RequestParam String mobileNumber) {

		iCardsService.createCard(mobileNumber);

//		return new ResponseEntity<>(new ResponseDto(CardsConstants.STATUS_201,CardsConstants.MESSAGE_201), HttpStatus.CREATED);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(CardsConstants.STATUS_201, CardsConstants.MESSAGE_201));
	}

	@GetMapping("/fetch")
	public ResponseEntity<CardsDto> fetchCardsDetails(@RequestHeader("eazybank-correlation-id") String correlationId,
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		logger.debug("eazyBank-correlation-id found : {}", correlationId);
		CardsDto cardsDto = iCardsService.fetchCard(mobileNumber);
		return ResponseEntity.status(HttpStatus.OK).body(cardsDto);
	}

	@PutMapping("/update")
	public ResponseEntity<ResponseDto> updateCardsDetails(@Valid @RequestBody CardsDto cardsDto) {
		boolean isUpdated = iCardsService.updateCard(cardsDto);
		return ResponseEntity.status(isUpdated ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isUpdated ? CardsConstants.STATUS_200 : CardsConstants.STATUS_417,
						isUpdated ? CardsConstants.MESSAGE_200 : CardsConstants.MESSAGE_417_UPDATE));
	}

	@DeleteMapping("/delete")
	public ResponseEntity<ResponseDto> deleteCardsDetails(
			@RequestParam @Pattern(regexp = "$|[0-9]{10}", message = "Mobile number must be 10 digits") String mobileNumber) {
		boolean isDeleted = iCardsService.deleteCard(mobileNumber);
		return ResponseEntity.status(isDeleted ? HttpStatus.OK : HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ResponseDto(isDeleted ? CardsConstants.STATUS_200 : CardsConstants.STATUS_417,
						isDeleted ? CardsConstants.MESSAGE_200 : CardsConstants.MESSAGE_417_DELETE));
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
	public ResponseEntity<CardsContactInfoDto> getContactInfo() {
		return ResponseEntity.ok(cardsContactInfoDto);
	}
}
