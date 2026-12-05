package com.bank.dto.customer;

import java.time.LocalDate;

import com.bank.dto.address.AddressUpdateDTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for partially or fully updating an existing
 * {@link com.bank.model.Customer}. Null fields are ignored by the service layer
 * during updates.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "CustomerUpdate", description = "${swagger.customer.update.description}")
public class CustomerUpdateDTO {

	/**
	 * Updated customer first name (optional).
	 */
	@Size(max = 60, message = "{customer.firstName.size}")
	@Pattern(regexp = ".*\\S.*", message = "{customer.firstName.blank}")
	@Schema(description = "${swagger.customer.field.firstName.description}", example = "${swagger.customer.field.firstName.example}", maxLength = 60, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String firstName;

	/**
	 * Updated customer last name (optional).
	 */
	@Size(max = 60, message = "{customer.lastName.size}")
	@Pattern(regexp = ".*\\S.*", message = "{customer.lastName.blank}")
	@Schema(description = "${swagger.customer.field.lastName.description}", example = "${swagger.customer.field.lastName.example}", maxLength = 60, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String lastName;

	/**
	 * Updated customer date of birth (optional).
	 */
	@Past(message = "{customer.birthDate.past}")
	@Schema(description = "${swagger.customer.field.dateOfBirth.description}", example = "${swagger.customer.field.dateOfBirth.example}", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private LocalDate dateOfBirth;

	/**
	 * Updated customer contact number (optional).
	 */
	@Size(max = 15, message = "{customer.contactNumber.size}")
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "{customer.contactNumber.pattern}")
	@Schema(description = "${swagger.customer.field.contactNumber.description}", example = "${swagger.customer.field.contactNumber.example}", maxLength = 15, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String contactNumber;

	/**
	 * Updated customer email address (optional).
	 */
	@Email(message = "{customer.email.invalid}")
	@Size(max = 100, message = "{customer.email.size}")
	@Schema(description = "${swagger.customer.field.email.description}", example = "${swagger.customer.field.email.example}", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String email;

	/**
	 * Updated address details for the customer (optional).
	 */
	@Valid
	@Schema(description = "${swagger.customer.field.address.update.description}", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private AddressUpdateDTO address;
}