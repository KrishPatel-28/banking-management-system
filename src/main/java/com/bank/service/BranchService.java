package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.branch.BranchRequestDTO;
import com.bank.dto.branch.BranchResponseDTO;
import com.bank.dto.branch.BranchUpdateDTO;
import com.bank.exception.ConflictException;
import com.bank.exception.NotFoundException;
import com.bank.model.Branch;

public interface BranchService {
	BranchResponseDTO create(BranchRequestDTO branchRequestDTO) throws ConflictException;

	BranchResponseDTO update(UUID uuid, BranchUpdateDTO branchUpdateDTO) throws NotFoundException;

	BranchResponseDTO get(UUID uuid) throws NotFoundException;

	Branch getEntity(UUID uuid) throws NotFoundException;

	List<BranchResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDirection);

	void delete(UUID uuid) throws NotFoundException;

	boolean existsByUuid(UUID uuid);
}
