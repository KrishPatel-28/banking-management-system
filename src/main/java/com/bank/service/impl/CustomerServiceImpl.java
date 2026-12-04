package com.bank.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dto.CustomerRequestDTO;
import com.bank.dto.CustomerResponseDTO;
import com.bank.dto.CustomerUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.CustomerMapper;
import com.bank.model.Customer;
import com.bank.repository.CustomerRepository;
import com.bank.service.CustomerService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {
	private CustomerRepository customerRepository;
	private CustomerMapper customerMapper;
	private MessageByLocaleService messageByLocaleService;

	@Override
	public CustomerResponseDTO create(CustomerRequestDTO customerRequestDTO) throws ConflictException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CustomerResponseDTO get(UUID uuid) throws NotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Customer getEntity(UUID uuid) throws NotFoundException {
		// TODO Auto-generated method stub
		return null;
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
	public CustomerResponseDTO update(CustomerUpdateDTO customerUpdateDTO) throws ConflictException, NotFoundException {
		// TODO Auto-generated method stub
		return null;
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
