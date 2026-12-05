package com.bank.dto.customer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.bank.dto.address.AddressResponseDTO;
import com.bank.enums.KycStatus;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response DTO representing public {@link com.bank.model.Customer} details
 * returned to API clients.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "CustomerResponse", description = "Detailed customer representation returned by the API")
public class CustomerResponseDTO {

	/**
	 * Publicly exposed unique identifier for the customer.
	 */
	@Schema(description = "Publicly exposed UUID of the customer", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	/**
	 * Customer's legal first name.
	 */
	@Schema(description = "Customer's legal first name (max 60 characters)", example = "Aarav", accessMode = Schema.AccessMode.READ_ONLY)
	private String firstName;

	/**
	 * Customer's legal last name.
	 */
	@Schema(description = "Customer's legal last name (max 60 characters)", example = "Patel", accessMode = Schema.AccessMode.READ_ONLY)
	private String lastName;

	/**
	 * Customer's legal PAN number.
	 */
	@Schema(description = "Customer's unique Permanent Account Number (PAN)", example = "ABCDE1234F", accessMode = Schema.AccessMode.READ_ONLY)
	private String panNumber;

	/**
	 * Customer's date of birth.
	 */
	@Schema(description = "Customer's date of birth (YYYY-MM-DD, must be in the past)", example = "1998-05-14", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDate dateOfBirth;

	/**
	 * Customer's contact phone number.
	 */
	@Schema(description = "Customer's contact phone number (10 to 15 digits, optional leading '+')", example = "+919876543210", accessMode = Schema.AccessMode.READ_ONLY)
	private String contactNumber;

	/**
	 * Customer's email address.
	 */
	@Schema(description = "Optional email address of the customer (max 100 characters)", example = "aarav.patel@example.com", accessMode = Schema.AccessMode.READ_ONLY)
	private String email;

	/**
	 * Current KYC verification status of the customer.
	 */
	@Schema(description = "Current KYC verification status of the customer", example = "PENDING", accessMode = Schema.AccessMode.READ_ONLY)
	private KycStatus kycStatus;

	/**
	 * Physical address details of the customer.
	 */
	@Schema(description = "Address assigned to the customer", accessMode = Schema.AccessMode.READ_ONLY)
	private AddressResponseDTO address;

	/**
	 * Timestamp when the customer record was created.
	 */
	@Schema(description = "Timestamp when the customer was created", example = "2026-12-04T10:30:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the customer record was last updated.
	 */
	@Schema(description = "Timestamp when the customer was last modified", example = "2026-12-04T11:15:00", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}