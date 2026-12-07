package com.bank.dto.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.bank.enums.AccountStatus;
import com.bank.enums.AccountType;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response DTO representing public {@link com.bank.model.Account} details
 * returned to API clients.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "AccountResponse", description = "Detailed bank account representation returned by the API")
public class AccountResponseDTO {

	/**
	 * Publicly exposed unique identifier for the account.
	 */
	@Schema(description = "${swagger.account.field.uuid.description}", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	/**
	 * Unique system-generated account number.
	 */
	@Schema(description = "${swagger.account.field.accountNo.description}", example = "482910384756", accessMode = Schema.AccessMode.READ_ONLY)
	private String accountNo;

	/**
	 * Type of bank account.
	 */
	@Schema(description = "${swagger.account.field.accountType.description}", example = "SAVING", accessMode = Schema.AccessMode.READ_ONLY)
	private AccountType accountType;

	/**
	 * Current account balance.
	 */
	@Schema(description = "${swagger.account.field.balance.description}", example = "0.0000", accessMode = Schema.AccessMode.READ_ONLY)
	private BigDecimal balance;

	/**
	 * Current operational status of the account.
	 */
	@Schema(description = "${swagger.account.field.status.description}", example = "ACTIVE", accessMode = Schema.AccessMode.READ_ONLY)
	private AccountStatus status;

	/**
	 * Public UUID of the branch where the account is held.
	 */
	@Schema(description = "${swagger.account.field.branchUuid.description}", example = "8a1f3b2c-1234-4567-89ab-cdef01234567", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID branchUuid;

	/**
	 * Public UUID of the customer who owns the account.
	 */
	@Schema(description = "${swagger.account.field.customerUuid.description}", example = "7c9e6679-7425-40de-944b-e07fc1f90ae7", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID customerUuid;

	/**
	 * Timestamp when the account record was created.
	 */
	@Schema(description = "${swagger.account.field.createdAt.description}", example = "2026-12-06T11:25:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the account record was last updated.
	 */
	@Schema(description = "${swagger.account.field.updatedAt.description}", example = "2026-12-06T11:25:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}