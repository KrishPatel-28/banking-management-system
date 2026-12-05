package com.bank.dto.address;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "AddressUpdate", description = "${swagger.address.update.description}")
public class AddressUpdateDTO {

	@Schema(description = "${swagger.address.update.street.description}", example = "204, CG Road", maxLength = 200, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 200, message = "{address.street.size}")
	@Pattern(regexp = ".*\\S.*", message = "{address.street.blank}")
	private String street;

	@Schema(description = "${swagger.address.update.city.description}", example = "Ahmedabad", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "{address.city.size}")
	@Pattern(regexp = ".*\\S.*", message = "{address.city.blank}")
	private String city;

	@Schema(description = "${swagger.address.update.state.description}", example = "Gujarat", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "{address.state.size}")
	@Pattern(regexp = ".*\\S.*", message = "{address.state.blank}")
	private String state;

	@Schema(description = "${swagger.address.update.pincode.description}", example = "380009", maxLength = 15, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 15, message = "{address.pincode.size}")
	@Pattern(regexp = "^[A-Za-z0-9\\s-]{4,15}$", message = "{address.pincode.pattern}")
	private String pincode;

	@Schema(description = "${swagger.address.update.country.description}", example = "India", maxLength = 100, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
	@Size(max = 100, message = "{address.country.size}")
	@Pattern(regexp = ".*\\S.*", message = "{address.country.blank}")
	private String country;
}