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
import com.bank.model.Address;
import com.bank.model.Customer;
import com.bank.repository.CustomerRepository;
import com.bank.service.AddressService;
import com.bank.service.CustomerService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service implementation for managing {@link Customer} entities. Handles
 * creation, partial updates, retrieval, pagination, and deletion using public
 * UUIDs.
 */
@Slf4j
@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;
	private final CustomerMapper customerMapper;
	private final MessageByLocaleService messageByLocaleService;
	private final AddressService addressService;

	/**
	 * Creates a new customer along with their mandatory physical address.
	 *
	 * @param customerRequestDTO DTO containing customer and address details
	 * @return created {@link CustomerResponseDTO}
	 * @throws ConflictException if a customer with conflicting unique details
	 *                           already exists
	 */
	@Override
	@Transactional
	public CustomerResponseDTO create(CustomerRequestDTO customerRequestDTO) throws ConflictException {
		log.info("Creating new customer: {} {}", customerRequestDTO.getFirstName(), customerRequestDTO.getLastName());

		if (customerRepository.existsByPanNumber(customerRequestDTO.getPanNumber())) {
			throw new ConflictException(messageByLocaleService.getMessage("customer.error.alreadyExist", null));
		}

		Address address = addressService.createEntity(customerRequestDTO.getAddress());
		Customer customer = customerMapper.toEntity(customerRequestDTO);
		customer.setAddress(address);

		Customer savedCustomer = customerRepository.save(customer);
		log.info("Customer created successfully with UUID: {}", savedCustomer.getUuid());

		return customerMapper.toDto(savedCustomer);
	}

	/**
	 * Retrieves a customer response DTO by their public UUID.
	 *
	 * @param uuid public UUID of the customer
	 * @return matching {@link CustomerResponseDTO}
	 * @throws NotFoundException if no customer is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public CustomerResponseDTO get(UUID uuid) throws NotFoundException {
		log.debug("Fetching customer DTO for UUID: {}", uuid);
		return customerMapper.toDto(getEntity(uuid));
	}

	/**
	 * Retrieves the managed {@link Customer} entity by their public UUID.
	 *
	 * @param uuid public UUID of the customer
	 * @return managed {@link Customer} entity
	 * @throws NotFoundException if no customer is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public Customer getEntity(UUID uuid) throws NotFoundException {
		log.debug("Fetching customer entity for UUID: {}", uuid);
		return customerRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Customer not found with UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("customer.error.notFound", new Object[] { uuid }));
		});
	}

	/**
	 * Retrieves a paginated and sorted list of customers.
	 *
	 * @param pageNo        zero-based page index
	 * @param pageSize      number of records per page
	 * @param sortBy        field name to sort by
	 * @param sortDirection sort direction ("asc" or "desc")
	 * @return list of {@link CustomerResponseDTO} for the requested page
	 */
	@Override
	@Transactional(readOnly = true)
	public List<CustomerResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection) {
		log.debug("Fetching customers - page: {}, size: {}, sortBy: {}, direction: {}", pageNo, pageSize, sortBy,
				sortDirection);

		Sort sort = sortDirection.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		List<Customer> customers = customerRepository.findAll(pageable).getContent();
		log.debug("Retrieved {} customer records", customers.size());

		return customerMapper.toDtoList(customers);
	}

	/**
	 * Partially updates an existing customer and delegates linked address updates
	 * to {@link AddressService}. Only non-null fields present in
	 * {@link CustomerUpdateDTO} are updated.
	 *
	 * @param uuid              public UUID of the customer to update
	 * @param customerUpdateDTO DTO containing fields to update
	 * @return updated {@link CustomerResponseDTO}
	 * @throws ConflictException if updated unique fields conflict with another
	 *                           customer
	 * @throws NotFoundException if no customer or linked address exists with the
	 *                           given UUID
	 */
	@Override
	@Transactional
	public CustomerResponseDTO update(UUID uuid, CustomerUpdateDTO customerUpdateDTO)
			throws ConflictException, NotFoundException {
		log.info("Updating customer with UUID: {}", uuid);

		Customer customer = getEntity(uuid);

		// Update customer scalar fields only when non-null values are provided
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

		// Delegate linked address update to AddressService within the same transaction
		if (customerUpdateDTO.getAddress() != null && customer.getAddress() != null) {
			addressService.update(customer.getAddress().getUuid(), customerUpdateDTO.getAddress());
		}

		Customer updatedCustomer = customerRepository.save(customer);
		log.info("Customer updated successfully with UUID: {}", updatedCustomer.getUuid());

		return customerMapper.toDto(updatedCustomer);
	}

	/**
	 * Deletes an existing customer by their public UUID.
	 *
	 * @param uuid public UUID of the customer to delete
	 * @throws NotFoundException if no customer exists with the given UUID
	 */
	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.info("Deleting customer with UUID: {}", uuid);

		if (!existsByUuid(uuid)) {
			log.warn("Customer deletion failed - not found with UUID: {}", uuid);
			throw new NotFoundException(
					messageByLocaleService.getMessage("customer.error.notFound", new Object[] { uuid }));
		}

		customerRepository.deleteByUuid(uuid);
		log.info("Customer deleted successfully with UUID: {}", uuid);
	}

	/**
	 * Checks whether a customer exists for the given public UUID.
	 *
	 * @param uuid public UUID to verify
	 * @return {@code true} if a customer exists with the given UUID, {@code false}
	 *         otherwise
	 */
	@Override
	@Transactional(readOnly = true)
	public boolean existsByUuid(UUID uuid) {
		log.debug("Checking existence of customer with UUID: {}", uuid);
		return customerRepository.existsByUuid(uuid);
	}
}