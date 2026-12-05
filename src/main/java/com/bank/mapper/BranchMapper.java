package com.bank.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.bank.dto.branch.BranchRequestDTO;
import com.bank.dto.branch.BranchResponseDTO;
import com.bank.dto.branch.BranchUpdateDTO;
import com.bank.model.Branch;

@Component
public class BranchMapper {
	public Branch toEntity(BranchRequestDTO branchRequestDTO) {
		Branch branch = new Branch();
		BeanUtils.copyProperties(branchRequestDTO, branch);
		return branch;
	}

	public Branch toEntity(BranchUpdateDTO branchUpdateDTO) {
		Branch branch = new Branch();
		BeanUtils.copyProperties(branchUpdateDTO, branch);
		return branch;
	}

	public BranchResponseDTO toDto(Branch branch) {
		BranchResponseDTO branchResponseDTO = new BranchResponseDTO();
		BeanUtils.copyProperties(branch, branchResponseDTO);
		return branchResponseDTO;
	}

	public List<BranchResponseDTO> toDtoList(List<Branch> branches) {
		return branches.stream().map(this::toDto).toList();
	}
}
