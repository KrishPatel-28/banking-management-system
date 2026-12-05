package com.bank.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	boolean existsByUuid(UUID uuid);

	Optional<Customer> findByUuid(UUID uuid);

	void deleteByUuid(UUID uuid);

	boolean existsByPanNumber(String panNumber);
}
