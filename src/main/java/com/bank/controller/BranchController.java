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

import com.bank.dto.branch.BranchRequestDTO;
import com.bank.dto.branch.BranchResponseDTO;
import com.bank.dto.branch.BranchUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.responseHandler.GenericResponseHandlers;
import com.bank.service.BranchService;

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
 * REST controller exposing endpoints for managing {@link com.bank.model.Branch}
 * resources.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/branch")
@Tag(name = "${swagger.branch.tag.name}", description = "${swagger.branch.tag.description}")
public class BranchController {

	private final BranchService branchService;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Creates a new bank branch along with its associated address.
	 *
	 * @param branchRequestDTO validated payload containing branch and address
	 *                         details
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing created {@link BranchResponseDTO}
	 * @throws ConflictException if a branch with the same branch code or name
	 *                           already exists
	 */
	@PostMapping
	@Operation(summary = "${swagger.branch.create.summary}", description = "${swagger.branch.create.description}")
	@ApiResponse(responseCode = "200", // or "201" for create
			description = "${swagger.branch.getByUuid.response.200}", content = @Content(mediaType = "application/json", schema = @Schema(implementation = BranchResponseDTO.class)))
	public ResponseEntity<Object> create(@Valid @RequestBody BranchRequestDTO branchRequestDTO)
			throws ConflictException {
		log.info("REST request to create branch with code: {}", branchRequestDTO.getBranchCode());

		BranchResponseDTO createdBranch = branchService.create(branchRequestDTO);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.CREATED)
				.setMessage(messageByLocaleService.getMessage("branch.response.created", null)).setData(createdBranch)
				.create();
	}

	/**
	 * Partially updates an existing bank branch and its linked address by public
	 * UUID.
	 *
	 * @param uuid            public UUID of the branch to update
	 * @param branchUpdateDTO validated payload containing fields to update
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing updated {@link BranchResponseDTO}
	 * @throws NotFoundException if no branch exists with the given UUID
	 */
	@PutMapping("/{uuid}")
	@Operation(summary = "${swagger.branch.update.summary}", description = "${swagger.branch.update.description}")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "${swagger.branch.update.response.200}"),
			@ApiResponse(responseCode = "400", description = "${swagger.common.response.400}"),
			@ApiResponse(responseCode = "404", description = "${swagger.branch.response.404}") })
	public ResponseEntity<Object> update(
			@Parameter(description = "${swagger.branch.param.uuid.description}", required = true) @PathVariable UUID uuid,
			@Valid @RequestBody BranchUpdateDTO branchUpdateDTO) throws NotFoundException {
		log.info("REST request to update branch with UUID: {}", uuid);

		BranchResponseDTO updatedBranch = branchService.update(uuid, branchUpdateDTO);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("branch.response.updated", null)).setData(updatedBranch)
				.create();
	}

	/**
	 * Retrieves a single bank branch by its public UUID.
	 *
	 * @param uuid public UUID of the branch
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing matching {@link BranchResponseDTO}
	 * @throws NotFoundException if no branch exists with the given UUID
	 */
	@GetMapping("/{uuid}")
	@Operation(summary = "${swagger.branch.getByUuid.summary}", description = "${swagger.branch.getByUuid.description}")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "${swagger.branch.getByUuid.response.200}"),
			@ApiResponse(responseCode = "404", description = "${swagger.branch.response.404}") })
	public ResponseEntity<Object> get(
			@Parameter(description = "${swagger.branch.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.debug("REST request to fetch branch with UUID: {}", uuid);

		BranchResponseDTO branch = branchService.get(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("branch.response.fetched", null)).setData(branch)
				.create();
	}

	/**
	 * Retrieves a paginated and sorted list of bank branches.
	 *
	 * @param pageNo        zero-based page index (defaults to 0)
	 * @param pageSize      number of records per page (defaults to 10)
	 * @param sortBy        field name to sort by (defaults to {@code createdAt})
	 * @param sortDirection sort direction ({@code asc} or {@code desc}, defaults to
	 *                      {@code desc})
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         containing list of {@link BranchResponseDTO}
	 */
	@GetMapping
	@Operation(summary = "${swagger.branch.getAll.summary}", description = "${swagger.branch.getAll.description}")
	@ApiResponse(responseCode = "200", description = "${swagger.branch.getAll.response.200}", content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = BranchResponseDTO.class))))
	public ResponseEntity<Object> getAll(
			@Parameter(description = "${swagger.pagination.param.pageNo.description}") @RequestParam(defaultValue = "0") int pageNo,
			@Parameter(description = "${swagger.pagination.param.pageSize.description}") @RequestParam(defaultValue = "10") int pageSize,
			@Parameter(description = "${swagger.pagination.param.sortBy.description}") @RequestParam(defaultValue = "createdAt") String sortBy,
			@Parameter(description = "${swagger.pagination.param.sortDirection.description}") @RequestParam(defaultValue = "desc") String sortDirection) {
		log.debug("REST request to fetch branches - pageNo: {}, pageSize: {}, sortBy: {}, sortDirection: {}", pageNo,
				pageSize, sortBy, sortDirection);

		List<BranchResponseDTO> branches = branchService.get(pageNo, pageSize, sortBy, sortDirection);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("branch.response.fetched", null)).setData(branches)
				.create();
	}

	/**
	 * Deletes a bank branch by its public UUID.
	 *
	 * @param uuid public UUID of the branch to delete
	 * @return {@link ResponseEntity} built via {@link GenericResponseHandlers}
	 *         confirming deletion
	 * @throws NotFoundException if no branch exists with the given UUID
	 */
	@DeleteMapping("/{uuid}")
	@Operation(summary = "${swagger.branch.delete.summary}", description = "${swagger.branch.delete.description}")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "${swagger.branch.delete.response.200}"),
			@ApiResponse(responseCode = "404", description = "${swagger.branch.response.404}") })
	public ResponseEntity<Object> delete(
			@Parameter(description = "${swagger.branch.param.uuid.description}", required = true) @PathVariable UUID uuid)
			throws NotFoundException {
		log.info("REST request to delete branch with UUID: {}", uuid);

		branchService.delete(uuid);

		return new GenericResponseHandlers.Builder().setStatus(HttpStatus.OK)
				.setMessage(messageByLocaleService.getMessage("branch.response.deleted", null)).create();
	}
}