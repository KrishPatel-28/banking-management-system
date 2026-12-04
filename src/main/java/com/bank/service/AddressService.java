package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.AddressRequestDTO;
import com.bank.dto.AddressResponseDTO;
import com.bank.dto.AddressUpdateDTO;
import com.bank.exception.NotFoundException;
import com.bank.model.Address;

public interface AddressService {
	AddressResponseDTO create(AddressRequestDTO addressRequestDTO);

	AddressResponseDTO update(UUID uuid, AddressUpdateDTO addressUpdateDTO) throws NotFoundException;

	AddressResponseDTO getAddress(UUID uuid) throws NotFoundException;

	Address getAddressEntity(UUID uuid) throws NotFoundException;

	List<AddressResponseDTO> getAddress(int pageNo, int pageSize, String sortBy, String sortDirection);

	void deleteAddress(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);
}
