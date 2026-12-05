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

import com.bank.dto.customer.CustomerRequestDTO;
import com.bank.dto.customer.CustomerResponseDTO;
import com.bank.dto.customer.CustomerUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.responseHandler.GenericResponseHandlers;
import com.bank.service.CustomerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * REST controller exposing endpoints for managing
 * {@link com.bank.model.Customer} resources.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/customer")
@Tag(name = "${swagger.customer.tag.name}", description = "${swagger.customer.tag.description}")
public class CustomerController {

	private final CustomerService customerService;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Creates a new bank customer along with their mandatory physical address.
	 *
	 * @param customerRequestDTO validated payload containing customer and address
	 *                           details
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing created {@link CustomerResponseDTO}
	 * @throws ConflictException if a customer with the same PAN, contact number, or
	 *                           email already exists
	 */
	@PostMapping
	@Operation(summary = "${swagger.customer.create.summary}", description = "${swagger.customer.create.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "${swagger.customer.create.response.201}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomerResponseDTO.class))),
			@ApiResponse(responseCode = "400", description = "${swagger.common.response.400}", content = @Content),
			@ApiResponse(responseCode = "409", description = "${swagger.customer.create.response.409}", content = @Content) })
	public ResponseEntity<Object> create(@Valid @RequestBody CustomerRequestDTO customerRequestDTO)
			throws ConflictException {
		log.info("REST request to create customer with PAN: {}", customerRequestDTO.getPanNumber());

		CustomerResponseDTO customer = customerService.create(customerRequestDTO);
		log.info("Customer created with UUID: {}", customer.getUuid());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED)
				.setMessage(messageByLocaleService.getMessage("customer.response.created", null)).setData(customer)
				.create();
	}

	/**
	 * Partially updates an existing customer and their linked address by public
	 * UUID.
	 *
	 * @param uuid              public UUID of the customer to update
	 * @param customerUpdateDTO validated payload containing fields to update
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing updated {@link CustomerResponseDTO}
	 * @throws ConflictException if updated contact number or email conflicts with
	 *                           another customer
	 * @throws NotFoundException if no customer exists with the given UUID
	 */
	@PutMapping("/{uuid}")
	@Operation(summary = "${swagger.customer.update.summary}", description = "${swagger.customer.update.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.customer.update.response.200}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomerResponseDTO.class))),
			@ApiResponse(responseCode = "400", description = "${swagger.common.response.400}", content = @Content),
			@ApiResponse(responseCode = "404", description = "${swagger.customer.response.404}", content = @Content),
			@ApiResponse(responseCode = "409", description = "${swagger.customer.update.response.409}", content = @Content) })
	public ResponseEntity<Object> update(
			@Parameter(description = "${swagger.customer.param.uuid.description}", required = true) @PathVariable UUID uuid,
			@Valid @RequestBody CustomerUpdateDTO customerUpdateDTO) throws ConflictException, NotFoundException {
		log.info("REST request to update customer with UUID: {}", uuid);

		CustomerResponseDTO customer = customerService.update(uuid, customerUpdateDTO);
		log.debug("Customer updated successfully for UUID: {}", uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("customer.response.updated", null)).setData(customer)
				.create();
	}

	/**
	 * Retrieves a single customer by their public UUID.
	 *
	 * @param uuid public UUID of the customer
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing matching {@link CustomerResponseDTO}
	 * @throws NotFoundException if no customer exists with the given UUID
	 */
	@GetMapping("/{uuid}")
	@Operation(summary = "${swagger.customer.getByUuid.summary}", description = "${swagger.customer.getByUuid.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.customer.getByUuid.response.200}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CustomerResponseDTO.class))),
			@ApiResponse(responseCode = "404", description = "${swagger.customer.response.404}", content = @Content) })
	public ResponseEntity<Object> get(
			@Parameter(description = "${swagger.customer.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.debug("REST request to fetch customer with UUID: {}", uuid);

		CustomerResponseDTO customer = customerService.get(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("customer.response.fetched", null)).setData(customer)
				.create();
	}

	/**
	 * Retrieves a paginated and sorted list of bank customers.
	 *
	 * @param pageNo        zero-based page index (defaults to 0)
	 * @param pageSize      number of records per page (defaults to 10)
	 * @param sortBy        field name to sort by (defaults to {@code createdAt})
	 * @param sortDirection sort direction ({@code asc} or {@code desc}, defaults to
	 *                      {@code desc})
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing list of {@link CustomerResponseDTO}
	 */
	@GetMapping
	@Operation(summary = "${swagger.customer.getAll.summary}", description = "${swagger.customer.getAll.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.customer.getAll.response.200}", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = CustomerResponseDTO.class)))) })
	public ResponseEntity<Object> get(
			@Parameter(description = "${swagger.pagination.param.pageNo.description}") @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = "${swagger.pagination.param.pageSize.description}") @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = "${swagger.pagination.param.sortBy.description}") @RequestParam(defaultValue = "createdAt") String sortBy,
			@Parameter(description = "${swagger.pagination.param.sortDirection.description}") @RequestParam(defaultValue = "desc") String sortDirection) {
		log.debug("REST request to fetch customers - pageNo: {}, pageSize: {}, sortBy: {}, sortDirection: {}", pageNo,
				pageSize, sortBy, sortDirection);

		List<CustomerResponseDTO> customers = customerService.get(pageNo, pageSize, sortBy, sortDirection);
		log.debug("Returning {} customer records", customers.size());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("customer.response.fetched", null)).setData(customers)
				.create();
	}

	/**
	 * Deletes a customer by their public UUID.
	 *
	 * @param uuid public UUID of the customer to delete
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         confirming deletion
	 * @throws NotFoundException if no customer exists with the given UUID
	 */
	@DeleteMapping("/{uuid}")
	@Operation(summary = "${swagger.customer.delete.summary}", description = "${swagger.customer.delete.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.customer.delete.response.200}", content = @Content),
			@ApiResponse(responseCode = "404", description = "${swagger.customer.response.404}", content = @Content) })
	public ResponseEntity<Object> delete(
			@Parameter(description = "${swagger.customer.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.info("REST request to delete customer with UUID: {}", uuid);

		customerService.delete(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("customer.response.deleted", null)).create();
	}
}