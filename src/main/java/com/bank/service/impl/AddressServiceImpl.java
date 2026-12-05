package com.bank.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dto.address.AddressRequestDTO;
import com.bank.dto.address.AddressResponseDTO;
import com.bank.dto.address.AddressUpdateDTO;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.AddressMapper;
import com.bank.model.Address;
import com.bank.repository.AddressRepository;
import com.bank.service.AddressService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service implementation for managing {@link Address} entities. Handles
 * creation, partial updates, paginated retrieval, existence checks, and
 * deletion.
 */
@Slf4j
@AllArgsConstructor
@Service
public class AddressServiceImpl implements AddressService {

	private final AddressRepository addressRepository;
	private final AddressMapper addressMapper;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Creates and persists a new address from the provided request payload.
	 *
	 * @param addressRequestDTO the request DTO containing address details
	 * @return the persisted address mapped to {@link AddressResponseDTO}
	 */
	@Override
	@Transactional
	public AddressResponseDTO create(AddressRequestDTO addressRequestDTO) {
		log.info("Creating new address for city: {}, state: {}", addressRequestDTO.getCity(),
				addressRequestDTO.getState());

		Address address = addressMapper.toEntity(addressRequestDTO);
		Address savedAddress = addressRepository.save(address);

		log.info("Address created successfully with UUID: {}", savedAddress.getUuid());
		return addressMapper.toDto(savedAddress);
	}

	/**
	 * Creates and persists a new address from the provided request payload.
	 *
	 * @param addressRequestDTO the request DTO containing address details
	 * @return the persisted address {@link Address}
	 */
	@Override
	@Transactional
	public Address createEntity(AddressRequestDTO addressRequestDTO) {
		return addressRepository.save(addressMapper.toEntity(addressRequestDTO));
	}

	/**
	 * Partially updates an existing address identified by its public UUID. Flushes
	 * changes immediately so updated audit timestamps are reflected in the
	 * response.
	 *
	 * @param uuid             the public UUID of the address to update
	 * @param addressUpdateDTO the DTO containing fields to update
	 * @return the updated address mapped to {@link AddressResponseDTO}
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@Override
	@Transactional
	public AddressResponseDTO update(UUID uuid, AddressUpdateDTO addressUpdateDTO) throws NotFoundException {
		log.info("Updating address with UUID: {}", uuid);
		Address address = getEntity(uuid);

		if (addressUpdateDTO.getStreet() != null) {
			address.setStreet(addressUpdateDTO.getStreet());
		}
		if (addressUpdateDTO.getCity() != null) {
			address.setCity(addressUpdateDTO.getCity());
		}
		if (addressUpdateDTO.getState() != null) {
			address.setState(addressUpdateDTO.getState());
		}
		if (addressUpdateDTO.getPincode() != null) {
			address.setPincode(addressUpdateDTO.getPincode());
		}
		if (addressUpdateDTO.getCountry() != null) {
			address.setCountry(addressUpdateDTO.getCountry());
		}

		Address updatedAddress = addressRepository.saveAndFlush(address);
		log.info("Address updated successfully for UUID: {}", updatedAddress.getUuid());
		return addressMapper.toDto(updatedAddress);
	}

	/**
	 * Retrieves an address DTO by its public UUID.
	 *
	 * @param uuid the public UUID of the address
	 * @return the matching {@link AddressResponseDTO}
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public AddressResponseDTO get(UUID uuid) throws NotFoundException {
		log.debug("Fetching address DTO for UUID: {}", uuid);
		Address address = addressRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Address not found for UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid }));
		});
		return addressMapper.toDto(address);
	}

	/**
	 * Retrieves the managed {@link Address} entity by its public UUID for internal
	 * service operations.
	 *
	 * @param uuid the public UUID of the address
	 * @return the matching {@link Address} entity
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public Address getEntity(UUID uuid) throws NotFoundException {
		log.debug("Fetching address entity for UUID: {}", uuid);
		return addressRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Address entity not found for UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid }));
		});
	}

	/**
	 * Retrieves a paginated and sorted list of addresses.
	 *
	 * @param pageNo        zero-based page index
	 * @param pageSize      number of records per page
	 * @param sortBy        entity field name to sort by
	 * @param sortDirection sort direction ("asc" or "desc")
	 * @return list of {@link AddressResponseDTO} for the requested page
	 */
	@Override
	@Transactional(readOnly = true)
	public List<AddressResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection) {
		log.debug("Fetching addresses page: {}, size: {}, sortBy: {}, sortDirection: {}", pageNo, pageSize, sortBy,
				sortDirection);

		Sort sort = sortDirection.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		List<AddressResponseDTO> addresses = addressMapper.toDtoList(addressRepository.findAll(pageable).getContent());

		log.debug("Fetched {} addresses for page {}", addresses.size(), pageNo);
		return addresses;
	}

	/**
	 * Deletes an address identified by its public UUID.
	 *
	 * @param uuid the public UUID of the address to delete
	 * @throws NotFoundException if no address exists with the given UUID
	 */
	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.info("Deleting address with UUID: {}", uuid);
		Address address = addressRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Cannot delete; address not found for UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid }));
		});

		addressRepository.delete(address);
		log.info("Address deleted successfully for UUID: {}", uuid);
	}

	/**
	 * Checks whether an address exists with the given public UUID.
	 *
	 * @param uuid the public UUID to check
	 * @return {@code true} if an address exists, {@code false} otherwise
	 */
	@Override
	@Transactional(readOnly = true)
	public boolean existsByUuid(UUID uuid) {
		log.debug("Checking existence of address with UUID: {}", uuid);
		return addressRepository.existsByUuid(uuid);
	}
}