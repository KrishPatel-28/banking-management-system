package com.bank.dto.address;

import java.time.LocalDateTime;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "AddressResponse", description = "Response payload containing address details")
public class AddressResponseDTO {

	@Schema(description = "Unique public UUID of the address", example = "550e8400-e29b-41d4-a716-446655440000", accessMode = Schema.AccessMode.READ_ONLY)
	private UUID uuid;

	@Schema(description = "Street address, building name, or locality", example = "101, SG Highway", accessMode = Schema.AccessMode.READ_ONLY)
	private String street;

	@Schema(description = "City name", example = "Ahmedabad", accessMode = Schema.AccessMode.READ_ONLY)
	private String city;

	@Schema(description = "State or union territory name", example = "Gujarat", accessMode = Schema.AccessMode.READ_ONLY)
	private String state;

	@Schema(description = "Postal or ZIP code", example = "380015", accessMode = Schema.AccessMode.READ_ONLY)
	private String pincode;

	@Schema(description = "Country name", example = "India", accessMode = Schema.AccessMode.READ_ONLY)
	private String country;

	@Schema(description = "Timestamp when the address was created", example = "2026-12-03T17:15:30", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime createdAt;

	@Schema(description = "Timestamp when the address was last updated", example = "2026-12-03T17:15:30", accessMode = Schema.AccessMode.READ_ONLY)
	private LocalDateTime updatedAt;
}