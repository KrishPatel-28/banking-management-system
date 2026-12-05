package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.customer.CustomerRequestDTO;
import com.bank.dto.customer.CustomerResponseDTO;
import com.bank.dto.customer.CustomerUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.model.Customer;

public interface CustomerService {
	CustomerResponseDTO create(CustomerRequestDTO customerRequestDTO) throws ConflictException;

	CustomerResponseDTO get(UUID uuid) throws NotFoundException;

	Customer getEntity(UUID uuid) throws NotFoundException;

	List<CustomerResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection);

	CustomerResponseDTO update(UUID uuid, CustomerUpdateDTO customerUpdateDTO)
			throws ConflictException, NotFoundException;

	void delete(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);
}
