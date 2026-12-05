package com.bank.dto.branch;

import com.bank.dto.address.AddressRequestDTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for creating a new {@link com.bank.model.Branch} along with its
 * mandatory address.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "BranchRequest", description = "Payload required to register a new bank branch")
public class BranchRequestDTO {

	/**
	 * Unique short code identifying the branch (e.g., IFSC/branch code).
	 */
	@NotBlank(message = "{branch.branchCode.notBlank}")
	@Size(max = 10, message = "{branch.branchCode.size}")
	@Schema(description = "${swagger.branch.field.branchCode.description}", example = "BNK0001024", maxLength = 10, requiredMode = Schema.RequiredMode.REQUIRED)
	private String branchCode;

	/**
	 * Official display name of the bank branch.
	 */
	@NotBlank(message = "{branch.name.notBlank}")
	@Size(max = 100, message = "{branch.name.size}")
	@Schema(description = "${swagger.branch.field.name.description}", example = "Thaltej Main Branch", maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	/**
	 * Unique official email address for branch correspondence.
	 */
	@NotBlank(message = "{branch.email.notBlank}")
	@Email(message = "{branch.email.invalid}")
	@Size(max = 100, message = "{branch.email.size}")
	@Schema(description = "${swagger.branch.field.email.description}", example = "thaltej.branch@bank.com", maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
	private String email;

	/**
	 * Unique branch phone number (10 to 15 digits, optional leading '+').
	 */
	@NotBlank(message = "{branch.contactNumber.notBlank}")
	@Size(max = 15, message = "{branch.contactNumber.size}")
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "{branch.contactNumber.pattern}")
	@Schema(description = "${swagger.branch.field.contactNumber.description}", example = "+919876543210", maxLength = 15, requiredMode = Schema.RequiredMode.REQUIRED)
	private String contactNumber;

	/**
	 * Physical address associated with the branch (1-to-1 mandatory relationship).
	 */
	@Valid
	@NotNull(message = "{branch.address.notNull}")
	@Schema(description = "${swagger.branch.field.address.request.description}", requiredMode = Schema.RequiredMode.REQUIRED)
	private AddressRequestDTO address;
}