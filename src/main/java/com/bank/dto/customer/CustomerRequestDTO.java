package com.bank.dto.customer;

import java.time.LocalDate;

import com.bank.dto.address.AddressRequestDTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for creating a new {@link com.bank.model.Customer} along with
 * their mandatory address.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "CustomerRequest", description = "Payload required to register a new bank customer")
public class CustomerRequestDTO {

	@NotBlank(message = "{customer.firstName.notBlank}")
	@Size(max = 60, message = "{customer.firstName.size}")
	@Schema(description = "Customer's legal first name (max 60 characters)", example = "Aarav", maxLength = 60, requiredMode = Schema.RequiredMode.REQUIRED)
	private String firstName;

	@NotBlank(message = "{customer.lastName.notBlank}")
	@Size(max = 60, message = "{customer.lastName.size}")
	@Schema(description = "Customer's legal last name (max 60 characters)", example = "Patel", maxLength = 60, requiredMode = Schema.RequiredMode.REQUIRED)
	private String lastName;

	@NotBlank(message = "{customer.panNumber.notBlank}")
	@Size(max = 50, message = "{customer.panNumber.size}")
	@Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "{customer.panNumber.pattern}")
	@Schema(description = "Customer's unique Permanent Account Number (PAN)", example = "ABCDE1234F", maxLength = 50, requiredMode = Schema.RequiredMode.REQUIRED)
	private String panNumber;

	@NotNull(message = "{customer.birthDate.notNull}")
	@Past(message = "{customer.birthDate.past}")
	@Schema(description = "Customer's date of birth (YYYY-MM-DD, must be in the past)", example = "1998-05-14", requiredMode = Schema.RequiredMode.REQUIRED)
	private LocalDate dateOfBirth;

	@NotBlank(message = "{customer.contactNumber.notBlank}")
	@Size(max = 15, message = "{customer.contactNumber.size}")
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "{customer.contactNumber.pattern}")
	@Schema(description = "Customer's contact phone number (10 to 15 digits, optional leading '+')", example = "+919876543210", maxLength = 15, requiredMode = Schema.RequiredMode.REQUIRED)
	private String contactNumber;

	@Email(message = "{customer.email.invalid}")
	@Size(max = 100, message = "{customer.email.size}")
	@Schema(description = "Optional email address of the customer (max 100 characters)", example = "aarav.patel@example.com", maxLength = 100)
	private String email;

	@Valid
	@NotNull(message = "{customer.address.notNull}")
	@Schema(description = "Address details to create and link with the customer", requiredMode = Schema.RequiredMode.REQUIRED)
	private AddressRequestDTO address;
}