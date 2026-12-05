package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.address.AddressRequestDTO;
import com.bank.dto.address.AddressResponseDTO;
import com.bank.dto.address.AddressUpdateDTO;
import com.bank.exception.NotFoundException;
import com.bank.model.Address;

public interface AddressService {
	AddressResponseDTO create(AddressRequestDTO addressRequestDTO);

	Address createEntity(AddressRequestDTO addressRequestDTO);

	AddressResponseDTO update(UUID uuid, AddressUpdateDTO addressUpdateDTO) throws NotFoundException;

	AddressResponseDTO get(UUID uuid) throws NotFoundException;

	Address getEntity(UUID uuid) throws NotFoundException;

	List<AddressResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection);

	void delete(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);
}
