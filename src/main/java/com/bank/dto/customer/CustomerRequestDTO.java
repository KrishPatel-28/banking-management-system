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
@Schema(name = "CustomerRequest", description = "${swagger.customer.request.description}")
public class CustomerRequestDTO {

	@NotBlank(message = "{customer.firstName.notBlank}")
	@Size(max = 60, message = "{customer.firstName.size}")
	@Schema(description = "${swagger.customer.field.firstName.description}", example = "${swagger.customer.field.firstName.example}", maxLength = 60, requiredMode = Schema.RequiredMode.REQUIRED)
	private String firstName;

	@NotBlank(message = "{customer.lastName.notBlank}")
	@Size(max = 60, message = "{customer.lastName.size}")
	@Schema(description = "${swagger.customer.field.lastName.description}", example = "${swagger.customer.field.lastName.example}", maxLength = 60, requiredMode = Schema.RequiredMode.REQUIRED)
	private String lastName;

	@NotBlank(message = "{customer.panNumber.notBlank}")
	@Size(max = 50, message = "{customer.panNumber.size}")
	@Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "{customer.panNumber.pattern}")
	@Schema(description = "${swagger.customer.field.panNumber.description}", example = "${swagger.customer.field.panNumber.example}", maxLength = 50, requiredMode = Schema.RequiredMode.REQUIRED)
	private String panNumber;

	@NotNull(message = "{customer.birthDate.notNull}")
	@Past(message = "{customer.birthDate.past}")
	@Schema(description = "${swagger.customer.field.dateOfBirth.description}", example = "${swagger.customer.field.DateOfBirth.example}", requiredMode = Schema.RequiredMode.REQUIRED)
	private LocalDate dateOfBirth;

	@NotBlank(message = "{customer.contactNumber.notBlank}")
	@Size(max = 15, message = "{customer.contactNumber.size}")
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "{customer.contactNumber.pattern}")
	@Schema(description = "${swagger.customer.field.contactNumber.description}", example = "${swagger.customer.field.contactNumber.example}", maxLength = 15, requiredMode = Schema.RequiredMode.REQUIRED)
	private String contactNumber;

	@Email(message = "{customer.email.invalid}")
	@Size(max = 100, message = "{customer.email.size}")
	@Schema(description = "${swagger.customer.field.email.description}", example = "${swagger.customer.field.email.example}", maxLength = 100)
	private String email;

	@Valid
	@NotNull(message = "{customer.address.notNull}")
	@Schema(description = "${swagger.customer.field.address.request.description}", requiredMode = Schema.RequiredMode.REQUIRED)
	private AddressRequestDTO address;
}