package com.bank.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Branch;

public interface BranchRepository extends JpaRepository<Branch, Long> {
	boolean existsByUuid(UUID uuid);

	Optional<Branch> findByUuid(UUID uuid);

	void deleteByUuid(UUID uuid);

	boolean existsByBranchCodeOrName(String branchCode, String name);
}
