package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.AddressRequestDTO;
import com.bank.dto.AddressResponseDTO;
import com.bank.model.Address;

public interface AddressService {
	AddressResponseDTO create(AddressRequestDTO addressRequestDTO);

	AddressResponseDTO getAddress(UUID uuid);

	Address getAddressEntity(UUID uuid);

	List<AddressResponseDTO> getAddress();

	void deleteAddress(UUID uuid);
}
