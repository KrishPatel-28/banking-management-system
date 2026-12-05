package com.bank.dto.address;

import java.time.LocalDateTime;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "AddressResponse", description = "${swagger.address.response.description}")
public class AddressResponseDTO {

	@Schema(description = "${swagger.address.response.uuid.description}", example = "550e8400-e29b-41d4-a716-446655440000", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	@Schema(description = "${swagger.address.response.street.description}", example = "101, SG Highway", accessMode = Schema.AccessMode.READ_ONLY)
	private String street;

	@Schema(description = "${swagger.address.response.city.description}", example = "Ahmedabad", accessMode = Schema.AccessMode.READ_ONLY)
	private String city;

	@Schema(description = "${swagger.address.response.state.description}", example = "Gujarat", accessMode = Schema.AccessMode.READ_ONLY)
	private String state;

	@Schema(description = "${swagger.address.response.pincode.description}", example = "380015", accessMode = Schema.AccessMode.READ_ONLY)
	private String pincode;

	@Schema(description = "${swagger.address.response.country.description}", example = "India", accessMode = Schema.AccessMode.READ_ONLY)
	private String country;

	@Schema(description = "${swagger.address.response.createdAt.description}", example = "2026-12-03T17:15:30", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	@Schema(description = "${swagger.address.response.updatedAt.description}", example = "2026-12-03T17:15:30", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}