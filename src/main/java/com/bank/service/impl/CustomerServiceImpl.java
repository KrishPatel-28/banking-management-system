package com.bank.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dto.customer.CustomerRequestDTO;
import com.bank.dto.customer.CustomerResponseDTO;
import com.bank.dto.customer.CustomerUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.CustomerMapper;
import com.bank.model.Customer;
import com.bank.repository.CustomerRepository;
import com.bank.service.AddressService;
import com.bank.service.CustomerService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
	private final CustomerRepository customerRepository;
	private final CustomerMapper customerMapper;
	private final MessageByLocaleService messageByLocaleService;
	private final AddressService addressService;

	@Override
	@Transactional
	public CustomerResponseDTO create(CustomerRequestDTO customerRequestDTO) throws ConflictException {
		Customer customer = customerMapper.toEntity(customerRequestDTO);
		return customerMapper.toDto(customerRepository.save(customer));
	}

	@Override
	@Transactional
	public CustomerResponseDTO get(UUID uuid) throws NotFoundException {
		return customerMapper.toDto(getEntity(uuid));
	}

	@Override
	@Transactional
	public Customer getEntity(UUID uuid) throws NotFoundException {
		return customerRepository.findByUuid(uuid).orElseThrow(() -> new NotFoundException(
				messageByLocaleService.getMessage("customer.error.notFound", new Object[] { uuid })));
	}

	@Override
	@Transactional
	public List<CustomerResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection) {

		Sort sort = sortDirection.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		return customerMapper.toDtoList(customerRepository.findAll(pageable).getContent());
	}

	@Override
	@Transactional
	public CustomerResponseDTO update(UUID uuid, CustomerUpdateDTO customerUpdateDTO)
			throws ConflictException, NotFoundException {

		Customer customer = getEntity(uuid);
		if (customerUpdateDTO.getFirstName() != null) {
			customer.setFirstName(customerUpdateDTO.getFirstName());
		}
		if (customerUpdateDTO.getLastName() != null) {
			customer.setLastName(customerUpdateDTO.getLastName());
		}
		if (customerUpdateDTO.getDateOfBirth() != null) {
			customer.setDateOfBirth(customerUpdateDTO.getDateOfBirth());
		}
		if (customerUpdateDTO.getContactNumber() != null) {
			customer.setContactNumber(customerUpdateDTO.getContactNumber());
		}
		if (customerUpdateDTO.getEmail() != null) {
			customer.setEmail(customerUpdateDTO.getEmail());
		}
		if (customerUpdateDTO.getAddress() != null && customer.getAddress() != null) {
			addressService.update(customer.getAddress().getUuid(), customerUpdateDTO.getAddress());
		}

		return customerMapper.toDto(customerRepository.save(customer));
	}

	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		if (!existsByUuid(uuid)) {
			throw new NotFoundException(
					messageByLocaleService.getMessage("customer.error.notFound", new Object[] { uuid }));
		}
		customerRepository.deleteByUuid(uuid);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByUuid(UUID uuid) {
		return customerRepository.existsByUuid(uuid);
	}
}
