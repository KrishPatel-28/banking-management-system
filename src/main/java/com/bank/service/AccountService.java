package com.bank.service;

import java.util.List;
import java.util.UUID;

import com.bank.dto.account.AccountRequestDTO;
import com.bank.dto.account.AccountResponseDTO;
import com.bank.exception.NotFoundException;
import com.bank.exception.ValidationException;
import com.bank.model.Account;

public interface AccountService {
	AccountResponseDTO create(AccountRequestDTO accountRequestDTO) throws NotFoundException, ValidationException;

	AccountResponseDTO get(UUID uuid) throws NotFoundException;

	Account getEntity(UUID uuid) throws NotFoundException;

	List<AccountResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDir);

	void delete(UUID uuid) throws NotFoundException;

	boolean existsByAccountNo(String accountNo);
}
