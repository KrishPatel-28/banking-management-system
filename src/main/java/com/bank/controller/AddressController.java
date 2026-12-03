package com.bank.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dto.AddressRequestDTO;
import com.bank.dto.AddressResponseDTO;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.service.AddressService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/bank/address")
public class AddressController {
	private AddressService addressService;
	private MessageByLocaleService messageByLocaleService;

	@GetMapping
	public ResponseEntity<AddressResponseDTO> getAddress(@RequestParam UUID uuid) throws NotFoundException {
		return ResponseEntity.ok(addressService.getAddress(uuid));
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<AddressResponseDTO>> getAllAddress(
			@RequestParam(required = false, defaultValue = "0") int pageNo,
			@RequestParam(required = false, defaultValue = "5") int pageSize,
			@RequestParam(required = false, defaultValue = "state") String sortBy,
			@RequestParam(required = false, defaultValue = "asc") String sortDirection) {
		return ResponseEntity.ok(addressService.getAddress(pageNo, pageSize, sortBy, sortDirection));
	}

	@PostMapping
	public ResponseEntity<AddressResponseDTO> insertAddress(@Valid @RequestBody AddressRequestDTO addressRequestDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(addressService.create(addressRequestDTO));
	}

	@DeleteMapping
	public ResponseEntity<String> deleteAddress(@RequestParam UUID uuid) throws NotFoundException {
		addressService.deleteAddress(uuid);
		return ResponseEntity.ok(messageByLocaleService.getMessage("address.response.deleted", null));
	}
}
