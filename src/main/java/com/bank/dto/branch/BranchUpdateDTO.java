package com.bank.dto.branch;

import com.bank.dto.address.AddressUpdateDTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Request DTO for partially or fully updating an existing
 * {@link com.bank.model.Branch}. Null fields are ignored by the service layer
 * during updates.
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "BranchUpdate", description = "Payload for updating existing bank branch fields")
public class BranchUpdateDTO {

	/**
	 * Updated branch name (optional).
	 */
	@Size(max = 100, message = "{branch.name.size}")
	@Pattern(regexp = ".*\\S.*", message = "{branch.name.blank}")
	@Schema(description = "${swagger.branch.field.name.description}", example = "Thaltej Main Branch", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String name;

	/**
	 * Updated unique branch email address (optional).
	 */
	@Email(message = "{branch.email.invalid}")
	@Size(max = 100, message = "{branch.email.size}")
	@Schema(description = "${swagger.branch.field.email.description}", example = "thaltej.branch@bank.com", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String email;

	/**
	 * Updated unique branch contact number (optional).
	 */
	@Size(max = 15, message = "{branch.contactNumber.size}")
	@Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "{branch.contactNumber.pattern}")
	@Schema(description = "${swagger.branch.field.contactNumber.description}", example = "+919876543210", maxLength = 15, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private String contactNumber;

	/**
	 * Updated address details for the branch (optional).
	 */
	@Valid
	@Schema(description = "${swagger.branch.field.address.update.description}", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	private AddressUpdateDTO address;
}