package com.bank.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dto.address.AddressRequestDTO;
import com.bank.dto.address.AddressResponseDTO;
import com.bank.dto.address.AddressUpdateDTO;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.responseHandler.GenericResponseHandlers;
import com.bank.service.AddressService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller for managing address resources. Exposes CRUD and paginated
 * retrieval endpoints using public UUID path identifiers.
 */
@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("/bank/address")
@Tag(name = "${swagger.address.tag.name}", description = "${swagger.address.tag.description}")
public class AddressController {

	private final AddressService addressService;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Fetches a single address by its public UUID.
	 *
	 * @param uuid the public UUID of the address
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing {@link AddressResponseDTO} with HTTP 200 status
	 * @throws NotFoundException if no address exists for the given UUID
	 */
	@Operation(summary = "${swagger.address.getByUuid.summary}", description = "${swagger.address.getByUuid.description}")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "${swagger.address.getByUuid.response.200}"),
			@ApiResponse(responseCode = "404", description = "${swagger.address.error.404}") })
	@GetMapping("/{uuid}")
	public ResponseEntity<Object> getAddress(
			@Parameter(description = "${swagger.address.uuid.description}", example = "550e8400-e29b-41d4-a716-446655440000") @PathVariable UUID uuid)
			throws NotFoundException {
		log.info("Received request to fetch address with UUID: {}", uuid);
		AddressResponseDTO response = addressService.get(uuid);
		log.debug("Successfully fetched address for UUID: {}", uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("address.response.fetched", null)).setData(response)
				.create();
	}

	/**
	 * Fetches a paginated and sorted list of addresses.
	 *
	 * @param pageNo        zero-based page index
	 * @param pageSize      number of records per page
	 * @param sortBy        entity field name to sort by
	 * @param sortDirection sort direction ("asc" or "desc")
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing list of {@link AddressResponseDTO} with HTTP 200 status
	 */
	@Operation(summary = "${swagger.address.getAll.summary}", description = "${swagger.address.getAll.description}")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "${swagger.address.getAll.response.200}") })
	@GetMapping
	public ResponseEntity<Object> getAllAddress(
			@Parameter(description = "${swagger.pagination.pageNo.description}", example = "0") @RequestParam(required = false, defaultValue = "0") int pageNo,

			@Parameter(description = "${swagger.pagination.pageSize.description}", example = "5") @RequestParam(required = false, defaultValue = "5") int pageSize,

			@Parameter(description = "${swagger.address.pagination.sortBy.description}", example = "state") @RequestParam(required = false, defaultValue = "state") String sortBy,

			@Parameter(description = "${swagger.pagination.sortDir.description}", example = "asc") @RequestParam(required = false, defaultValue = "asc") String sortDirection) {
		log.info("Received request to fetch all addresses - pageNo: {}, pageSize: {}, sortBy: {}, sortDirection: {}",
				pageNo, pageSize, sortBy, sortDirection);
		List<AddressResponseDTO> addresses = addressService.get(pageNo, pageSize, sortBy, sortDirection);
		log.debug("Returning {} address records", addresses.size());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("address.response.fetched", null)).setData(addresses)
				.create();
	}

	/**
	 * Creates a new address record.
	 *
	 * @param addressRequestDTO validated request payload containing address fields
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing created {@link AddressResponseDTO} with HTTP 201 status
	 */
	@Operation(summary = "${swagger.address.create.summary}", description = "${swagger.address.create.description}")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "${swagger.address.create.response.201}"),
			@ApiResponse(responseCode = "400", description = "${swagger.common.error.400}") })
	@PostMapping
	public ResponseEntity<Object> insertAddress(@Valid @RequestBody AddressRequestDTO addressRequestDTO) {
		log.info("Received request to create new address in city: {}", addressRequestDTO.getCity());
		AddressResponseDTO createdAddress = addressService.create(addressRequestDTO);
		log.info("Address created with UUID: {}", createdAddress.getUuid());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED)
				.setMessage(messageByLocaleService.getMessage("address.response.created", null)).setData(createdAddress)
				.create();
	}

	/**
	 * Partially updates an existing address identified by its public UUID.
	 *
	 * @param uuid             the public UUID of the address to update
	 * @param addressUpdateDTO validated payload containing fields to update
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing updated {@link AddressResponseDTO} with HTTP 200 status
	 * @throws NotFoundException if no address exists for the given UUID
	 */
	@Operation(summary = "${swagger.address.update.summary}", description = "${swagger.address.update.description}")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "${swagger.address.update.response.200}"),
			@ApiResponse(responseCode = "400", description = "${swagger.common.error.400}"),
			@ApiResponse(responseCode = "404", description = "${swagger.address.error.404}") })
	@PutMapping("/{uuid}")
	public ResponseEntity<Object> updateAddress(
			@Parameter(description = "${swagger.address.uuid.description}", example = "550e8400-e29b-41d4-a716-446655440000") @PathVariable UUID uuid,
			@Valid @RequestBody AddressUpdateDTO addressUpdateDTO) throws NotFoundException {
		log.info("Received request to update address with UUID: {}", uuid);
		AddressResponseDTO updatedAddress = addressService.update(uuid, addressUpdateDTO);
		log.info("Address updated successfully for UUID: {}", uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("address.response.updated", null)).setData(updatedAddress)
				.create();
	}

	/**
	 * Deletes an existing address identified by its public UUID.
	 *
	 * @param uuid the public UUID of the address to delete
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         confirming deletion with HTTP 200 status
	 * @throws NotFoundException if no address exists for the given UUID
	 */
	@Operation(summary = "${swagger.address.delete.summary}", description = "${swagger.address.delete.description}")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "${swagger.address.delete.response.200}"),
			@ApiResponse(responseCode = "404", description = "${swagger.address.error.404}") })
	@DeleteMapping("/{uuid}")
	public ResponseEntity<Object> deleteAddress(
			@Parameter(description = "${swagger.address.uuid.description}", example = "550e8400-e29b-41d4-a716-446655440000") @PathVariable UUID uuid)
			throws NotFoundException {
		log.info("Received request to delete address with UUID: {}", uuid);
		addressService.delete(uuid);
		log.info("Address deleted successfully for UUID: {}", uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("address.response.deleted", new Object[] { uuid }))
				.create();
	}
}