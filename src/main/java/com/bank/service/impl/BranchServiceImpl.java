package com.bank.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dto.branch.BranchRequestDTO;
import com.bank.dto.branch.BranchResponseDTO;
import com.bank.dto.branch.BranchUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.BranchMapper;
import com.bank.model.Address;
import com.bank.model.Branch;
import com.bank.repository.BranchRepository;
import com.bank.service.AddressService;
import com.bank.service.BranchService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service implementation for managing {@link Branch} entities. Handles
 * creation, partial updates, retrieval, pagination, and deletion using public
 * UUIDs.
 */
@Slf4j
@Service
@AllArgsConstructor
public class BranchServiceImpl implements BranchService {

	private final BranchRepository branchRepository;
	private final AddressService addressService;
	private final BranchMapper branchMapper;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Creates a new branch along with its associated address after checking for
	 * duplicates.
	 *
	 * @param branchRequestDTO DTO containing branch and address details
	 * @return created {@link BranchResponseDTO}
	 * @throws ConflictException if a branch with the same branch code or name
	 *                           already exists
	 */
	@Override
	@Transactional
	public BranchResponseDTO create(BranchRequestDTO branchRequestDTO) throws ConflictException {
		log.info("Creating new branch with code: {} and name: {}", branchRequestDTO.getBranchCode(),
				branchRequestDTO.getName());

		// Ensure branch code and name are unique before saving
		if (branchRepository.existsByBranchCodeOrName(branchRequestDTO.getBranchCode(), branchRequestDTO.getName())) {
			log.warn("Branch creation failed - duplicate branch code '{}' or name '{}'",
					branchRequestDTO.getBranchCode(), branchRequestDTO.getName());

			throw new ConflictException(messageByLocaleService.getMessage("branch.error.alreadyExist", null));
		}
		Address address = addressService.createEntity(branchRequestDTO.getAddress());
		Branch branch = branchMapper.toEntity(branchRequestDTO);
		branch.setAddress(address);
		Branch savedBranch = branchRepository.save(branch);

		log.info("Branch created successfully with UUID: {}", savedBranch.getUuid());
		return branchMapper.toDto(savedBranch);
	}

	/**
	 * Partially updates an existing branch and delegates linked address updates to
	 * {@link AddressService}. Only non-null fields present in
	 * {@link BranchUpdateDTO} are updated.
	 *
	 * @param uuid            public UUID of the branch to update
	 * @param branchUpdateDTO DTO containing fields to update
	 * @return updated {@link BranchResponseDTO}
	 * @throws NotFoundException if no branch or linked address exists with the
	 *                           given UUID
	 */
	@Override
	@Transactional
	public BranchResponseDTO update(UUID uuid, BranchUpdateDTO branchUpdateDTO) throws NotFoundException {
		log.info("Updating branch with UUID: {}", uuid);

		Branch existingBranch = getEntity(uuid);

		// Update branch scalar fields only when non-null values are provided

		if (branchUpdateDTO.getName() != null) {
			existingBranch.setName(branchUpdateDTO.getName());
		}
		if (branchUpdateDTO.getEmail() != null) {
			existingBranch.setEmail(branchUpdateDTO.getEmail());
		}
		if (branchUpdateDTO.getContactNumber() != null) {
			existingBranch.setContactNumber(branchUpdateDTO.getContactNumber());
		}

		// Delegate linked address update to AddressService within the same transaction
		if (branchUpdateDTO.getAddress() != null && existingBranch.getAddress() != null) {
			addressService.update(existingBranch.getAddress().getUuid(), branchUpdateDTO.getAddress());
		}

		Branch updatedBranch = branchRepository.save(existingBranch);
		log.info("Branch updated successfully with UUID: {}", updatedBranch.getUuid());

		return branchMapper.toDto(updatedBranch);
	}

	/**
	 * Retrieves a branch response DTO by its public UUID.
	 *
	 * @param uuid public UUID of the branch
	 * @return matching {@link BranchResponseDTO}
	 * @throws NotFoundException if no branch is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public BranchResponseDTO get(UUID uuid) throws NotFoundException {
		log.debug("Fetching branch DTO for UUID: {}", uuid);
		return branchMapper.toDto(getEntity(uuid));
	}

	/**
	 * Retrieves the managed {@link Branch} entity by its public UUID.
	 *
	 * @param uuid public UUID of the branch
	 * @return managed {@link Branch} entity
	 * @throws NotFoundException if no branch is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public Branch getEntity(UUID uuid) throws NotFoundException {
		log.debug("Fetching branch entity for UUID: {}", uuid);
		return branchRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Branch not found with UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("branch.error.notFound", new Object[] { uuid }));
		});
	}

	/**
	 * Retrieves a paginated and sorted list of branches.
	 *
	 * @param pageNo        zero-based page index
	 * @param pageSize      number of records per page
	 * @param sortBy        field name to sort by
	 * @param sortDirection sort direction ("asc" or "desc")
	 * @return list of {@link BranchResponseDTO} for the requested page
	 */
	@Override
	@Transactional(readOnly = true)
	public List<BranchResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection) {
		log.debug("Fetching branches - page: {}, size: {}, sortBy: {}, direction: {}", pageNo, pageSize, sortBy,
				sortDirection);

		Sort sort = sortDirection.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		List<Branch> branches = branchRepository.findAll(pageable).getContent();
		log.debug("Retrieved {} branch records", branches.size());

		return branchMapper.toDtoList(branches);
	}

	/**
	 * Deletes an existing branch by its public UUID.
	 *
	 * @param uuid public UUID of the branch to delete
	 * @throws NotFoundException if no branch exists with the given UUID
	 */
	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.info("Deleting branch with UUID: {}", uuid);

		if (!existsByUuid(uuid)) {
			log.warn("Branch deletion failed - not found with UUID: {}", uuid);
			throw new NotFoundException(
					messageByLocaleService.getMessage("branch.error.notFound", new Object[] { uuid }));
		}

		branchRepository.deleteByUuid(uuid);
		log.info("Branch deleted successfully with UUID: {}", uuid);
	}

	/**
	 * Checks whether a branch exists for the given public UUID.
	 *
	 * @param uuid public UUID to verify
	 * @return {@code true} if a branch exists with the given UUID, {@code false}
	 *         otherwise
	 */
	@Override
	@Transactional(readOnly = true)
	public boolean existsByUuid(UUID uuid) {
		log.debug("Checking existence of branch with UUID: {}", uuid);
		return branchRepository.existsByUuid(uuid);
	}
}