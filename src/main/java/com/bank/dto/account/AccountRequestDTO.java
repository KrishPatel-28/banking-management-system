package com.bank.dto.account;

import java.util.UUID;

import com.bank.enums.AccountType;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for opening a new {@link com.bank.model.Account} linked to an
 * existing {@link com.bank.model.Branch} and {@link com.bank.model.Customer}.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "AccountRequest", description = "Payload required to open a new bank account")
public class AccountRequestDTO {

	/**
	 * Type of bank account to open.
	 */
	@NotNull(message = "{account.accountType.notNull}")
	@Schema(description = "Type of account (SAVING, CURRENT, FIXED_DEPOSIT)", example = "SAVING", requiredMode = Schema.RequiredMode.REQUIRED)
	private AccountType accountType;

	/**
	 * Public UUID of the branch where the account is opened.
	 */
	@NotNull(message = "{account.branchUuid.notNull}")
	@Schema(description = "Public UUID of the bank branch", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6", requiredMode = Schema.RequiredMode.REQUIRED)
	private UUID branchUuid;

	/**
	 * Public UUID of the customer who owns the account.
	 */
	@NotNull(message = "{account.customerUuid.notNull}")
	@Schema(description = "Public UUID of the customer", example = "7c9e6679-7425-40de-944b-e07fc1f90ae7", requiredMode = Schema.RequiredMode.REQUIRED)
	private UUID customerUuid;
}