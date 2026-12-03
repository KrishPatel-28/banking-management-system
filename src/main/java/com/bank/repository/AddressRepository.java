package com.bank.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
	boolean existsByUuid(UUID uuid);

	Optional<Address> getByUuid(UUID uuid);

	void deleteByUuid(UUID uuid);

	Optional<Address> findByUuid(UUID uuid);
}
