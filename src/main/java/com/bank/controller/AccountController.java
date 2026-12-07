package com.bank.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.dto.account.AccountRequestDTO;
import com.bank.dto.account.AccountResponseDTO;
import com.bank.exception.NotFoundException;
import com.bank.exception.ValidationException;
import com.bank.locale.MessageByLocaleService;
import com.bank.responseHandler.GenericResponseHandlers;
import com.bank.service.AccountService;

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
 * {@link com.bank.model.Account} resources.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/account")
@Tag(name = "Account Management", description = "${swagger.account.tag.description}")
public class AccountController {

	private final AccountService accountService;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Opens a new bank account for an existing customer at a specified branch.
	 *
	 * @param accountRequestDTO validated payload containing account type, branch
	 *                          UUID, and customer UUID
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing created {@link AccountResponseDTO}
	 * @throws NotFoundException   if the referenced branch or customer does not
	 *                             exist
	 * @throws ValidationException
	 */
	@PostMapping
	@Operation(summary = "${swagger.account.create.summary}", description = "${swagger.account.create.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "${swagger.account.create.response.201}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountResponseDTO.class))),
			@ApiResponse(responseCode = "400", description = "${swagger.common.response.400}", content = @Content),
			@ApiResponse(responseCode = "404", description = "${swagger.account.response.404}", content = @Content) })
	public ResponseEntity<Object> create(@Valid @RequestBody AccountRequestDTO accountRequestDTO)
			throws NotFoundException, ValidationException {
		log.info("REST request to create {} account for customer UUID: {} at branch UUID: {}",
				accountRequestDTO.getAccountType(), accountRequestDTO.getCustomerUuid(),
				accountRequestDTO.getBranchUuid());

		AccountResponseDTO account = accountService.create(accountRequestDTO);
		log.info("Account created with UUID: {}", account.getUuid());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED).setData(account)
				.setMessage(messageByLocaleService.getMessage("account.response.created", null)).create();
	}

	/**
	 * Retrieves a single bank account by its public UUID.
	 *
	 * @param uuid public UUID of the account
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing matching {@link AccountResponseDTO}
	 * @throws NotFoundException if no account exists with the given UUID
	 */
	@GetMapping("/{uuid}")
	@Operation(summary = "${swagger.account.getByUuid.summary}", description = "${swagger.account.getByUuid.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.account.getByUuid.response.200}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountResponseDTO.class))),
			@ApiResponse(responseCode = "404", description = "${swagger.account.response.404}", content = @Content) })
	public ResponseEntity<Object> get(
			@Parameter(description = "${swagger.account.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.debug("REST request to fetch account with UUID: {}", uuid);

		AccountResponseDTO account = accountService.get(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(account)
				.setMessage(messageByLocaleService.getMessage("account.response.fetched", null)).create();
	}

	/**
	 * Retrieves a paginated and sorted list of bank accounts.
	 *
	 * @param pageNo   zero-based page index (defaults to 0)
	 * @param pageSize number of records per page (defaults to 10)
	 * @param sortBy   field name to sort by (defaults to {@code accountNo})
	 * @param sortDir  sort direction ({@code asc} or {@code desc}, defaults to
	 *                 {@code asc})
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing list of {@link AccountResponseDTO}
	 */
	@GetMapping
	@Operation(summary = "${swagger.account.getAll.summary}", description = "${swagger.account.getAll.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.account.getAll.response.200}", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AccountResponseDTO.class)))) })
	public ResponseEntity<Object> get(
			@Parameter(description = "${swagger.pagination.param.pageNo.description}") @RequestParam(required = false, defaultValue = "0") int pageNo,
			@Parameter(description = "${swagger.pagination.param.pageSize.description}") @RequestParam(required = false, defaultValue = "10") int pageSize,
			@Parameter(description = "${swagger.pagination.param.sortBy.description}") @RequestParam(required = false, defaultValue = "accountNo") String sortBy,
			@Parameter(description = "${swagger.pagination.param.sortDirection.description}") @RequestParam(required = false, defaultValue = "asc") String sortDir) {
		log.debug("REST request to fetch accounts - pageNo: {}, pageSize: {}, sortBy: {}, sortDir: {}", pageNo,
				pageSize, sortBy, sortDir);

		List<AccountResponseDTO> accounts = accountService.get(pageNo, pageSize, sortBy, sortDir);
		log.debug("Returning {} account records", accounts.size());

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK).setData(accounts)
				.setMessage(messageByLocaleService.getMessage("account.response.fetched", null)).create();
	}

	/**
	 * Deletes a bank account by its public UUID.
	 *
	 * @param uuid public UUID of the account to delete
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         confirming deletion
	 * @throws NotFoundException if no account exists with the given UUID
	 */
	@DeleteMapping("/{uuid}")
	@Operation(summary = "${swagger.account.delete.summary}", description = "${swagger.account.delete.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.account.delete.response.200}", content = @Content),
			@ApiResponse(responseCode = "404", description = "${swagger.account.response.404}", content = @Content) })
	public ResponseEntity<Object> delete(
			@Parameter(description = "${swagger.account.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.info("REST request to delete account with UUID: {}", uuid);

		accountService.delete(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("account.response.deleted", null)).create();
	}
}