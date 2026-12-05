package com.bank.dto.branch;

import java.time.LocalDateTime;
import java.util.UUID;

import com.bank.dto.address.AddressResponseDTO;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response DTO representing public {@link com.bank.model.Branch} details
 * returned to API clients.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "${swagger.branch.response.name}", description = "${swagger.branch.response.description}")
public class BranchResponseDTO {

	/**
	 * Publicly exposed unique identifier for the branch.
	 */
	@Schema(description = "${swagger.branch.field.uuid.description}", example = "${swagger.branch.field.uuid.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	/**
	 * Unique branch code.
	 */
	@Schema(description = "${swagger.branch.field.branchCode.description}", example = "${swagger.branch.field.branchCode.example}")
	private String branchCode;

	/**
	 * Official branch name.
	 */
	@Schema(description = "${swagger.branch.field.name.description}", example = "${swagger.branch.field.name.example}")
	private String name;

	/**
	 * Official branch email address.
	 */
	@Schema(description = "${swagger.branch.field.email.description}", example = "${swagger.branch.field.email.example}")
	private String email;

	/**
	 * Official branch contact number.
	 */
	@Schema(description = "${swagger.branch.field.contactNumber.description}", example = "${swagger.branch.field.contactNumber.example}")
	private String contactNumber;

	/**
	 * Physical address details of the branch.
	 */
	@Schema(description = "${swagger.branch.field.address.response.description}")
	private AddressResponseDTO address;

	/**
	 * Timestamp when the branch record was created.
	 */
	@Schema(description = "${swagger.branch.field.createdAt.description}", example = "${swagger.branch.field.createdAt.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the branch record was last updated.
	 */
	@Schema(description = "${swagger.branch.field.updatedAt.description}", example = "${swagger.branch.field.updatedAt.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}