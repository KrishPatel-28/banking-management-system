package com.bank.dto.address;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "AddressRequest", description = "Request payload for creating a new address")
public class AddressRequestDTO {

	@Schema(description = "${swagger.address.request.street.description}", example = "101, SG Highway", maxLength = 200, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "{address.street.notBlank}")
	@Size(max = 200, message = "{address.street.size}")
	private String street;

	@Schema(description = "${swagger.address.request.city.description}", example = "Ahmedabad", maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "{address.city.notBlank}")
	@Size(max = 100, message = "{address.city.size}")
	private String city;

	@Schema(description = "${swagger.address.request.state.description}", example = "Gujarat", maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "{address.state.notBlank}")
	@Size(max = 100, message = "{address.state.size}")
	private String state;

	@Schema(description = "${swagger.address.request.pincode.description}", example = "380015", maxLength = 15, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "{address.pincode.notBlank}")
	@Size(max = 15, message = "{address.pincode.size}")
	@Pattern(regexp = "^[A-Za-z0-9\\s-]{4,15}$", message = "{address.pincode.pattern}")
	private String pincode;

	@Schema(description = "${swagger.address.request.country.description}", example = "India", maxLength = 100, requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "{address.country.notBlank}")
	@Size(max = 100, message = "{address.country.size}")
	private String country;
}