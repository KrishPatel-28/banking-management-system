package com.bank.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
	boolean existsByAccountNo(String accountNo);

	boolean existsByUuid(UUID uuid);

	Optional<Account> findByUuid(UUID uuid);

}
