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
@Schema(name = "BranchResponse", description = "Detailed bank branch representation returned by the API")
public class BranchResponseDTO {

	/**
	 * Publicly exposed unique identifier for the branch.
	 */
	@Schema(description = "${swagger.branch.field.uuid.description}", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	/**
	 * Unique branch code.
	 */
	@Schema(description = "${swagger.branch.field.branchCode.description}", example = "BNK0001024", accessMode = Schema.AccessMode.READ_ONLY)
	private String branchCode;

	/**
	 * Official branch name.
	 */
	@Schema(description = "${swagger.branch.field.name.description}", example = "Thaltej Main Branch", accessMode = Schema.AccessMode.READ_ONLY)
	private String name;

	/**
	 * Official branch email address.
	 */
	@Schema(description = "${swagger.branch.field.email.description}", example = "thaltej.branch@bank.com", accessMode = Schema.AccessMode.READ_ONLY)
	private String email;

	/**
	 * Official branch contact number.
	 */
	@Schema(description = "${swagger.branch.field.contactNumber.description}", example = "+919876543210", accessMode = Schema.AccessMode.READ_ONLY)
	private String contactNumber;

	/**
	 * Physical address details of the branch.
	 */
	@Schema(description = "${swagger.branch.field.address.response.description}", accessMode = Schema.AccessMode.READ_ONLY)
	private AddressResponseDTO address;

	/**
	 * Timestamp when the branch record was created.
	 */
	@Schema(description = "${swagger.branch.field.createdAt.description}", example = "2026-12-04T10:30:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the branch record was last updated.
	 */
	@Schema(description = "${swagger.branch.field.updatedAt.description}", example = "2026-12-04T11:15:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}