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
@Schema(name = "CustomerResponse", description = "${swagger.customer.response.description}")
public class CustomerResponseDTO {

	/**
	 * Publicly exposed unique identifier for the customer.
	 */
	@Schema(description = "${swagger.customer.field.uuid.description}", example = "${swagger.customer.field.uuid.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	/**
	 * Customer's legal first name.
	 */
	@Schema(description = "${swagger.customer.field.firstName.description}", example = "${swagger.customer.field.firstName.example}")
	private String firstName;

	/**
	 * Customer's legal last name.
	 */
	@Schema(description = "${swagger.customer.field.lastName.description}", example = "${swagger.customer.field.lastName.example}")
	private String lastName;

	/**
	 * Customer's legal PAN number
	 */
	@Schema(description = "${swagger.customer.field.panNumber.description}", example = "${swagger.customer.field.panNumber.example}")
	private String panNumber;

	/**
	 * Customer's date of birth.
	 */
	@Schema(description = "${swagger.customer.field.dateOfBirth.description}", example = "${swagger.customer.field.dateOfBirth.example}")
	private LocalDate dateOfBirth;

	/**
	 * Customer's contact phone number.
	 */
	@Schema(description = "${swagger.customer.field.contactNumber.description}", example = "${swagger.customer.field.contactNumber.example}")
	private String contactNumber;

	/**
	 * Customer's email address.
	 */
	@Schema(description = "${swagger.customer.field.email.description}", example = "${swagger.customer.field.email.example}")
	private String email;

	/**
	 * Current KYC verification status of the customer.
	 */
	@Schema(description = "${swagger.customer.field.kycStatus.description}", example = "${swagger.customer.field.kycStatus.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private KycStatus kycStatus;

	/**
	 * Physical address details of the customer.
	 */
	@Schema(description = "${swagger.customer.field.address.response.description}")
	private AddressResponseDTO address;

	/**
	 * Timestamp when the customer record was created.
	 */
	@Schema(description = "${swagger.customer.field.createdAt.description}", example = "${swagger.customer.field.createdAt.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	/**
	 * Timestamp when the customer record was last updated.
	 */
	@Schema(description = "${swagger.customer.field.updatedAt.description}", example = "${swagger.customer.field.updatedAt.example}", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}