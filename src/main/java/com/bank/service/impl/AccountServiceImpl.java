package com.bank.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.dto.account.AccountRequestDTO;
import com.bank.dto.account.AccountResponseDTO;
import com.bank.enums.KycStatus;
import com.bank.exception.NotFoundException;
import com.bank.exception.ValidationException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.AccountMapper;
import com.bank.model.Account;
import com.bank.repository.AccountRepository;
import com.bank.service.AccountService;
import com.bank.service.BranchService;
import com.bank.service.CustomerService;
import com.bank.utility.Accounts;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Service implementation for managing {@link Account} entities. Handles account
 * creation with unique account number generation, retrieval, pagination, and
 * deletion using public UUIDs.
 */
@Slf4j
@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;
	private final BranchService branchService;
	private final CustomerService customerService;
	private final AccountMapper accountMapper;
	private final MessageByLocaleService messageByLocaleService;

	/**
	 * Opens a new bank account for an existing customer at the specified branch
	 * with a unique system-generated account number.
	 *
	 * @param accountRequestDTO DTO containing account type, branch UUID, and
	 *                          customer UUID
	 * @return created {@link AccountResponseDTO}
	 * @throws NotFoundException   if the referenced branch or customer does not
	 *                             exist
	 * @throws ValidationException
	 */
	@Override
	@Transactional
	public AccountResponseDTO create(AccountRequestDTO accountRequestDTO)
			throws NotFoundException, ValidationException {
		log.info("Creating new {} account for customer UUID: {} at branch UUID: {}", accountRequestDTO.getAccountType(),
				accountRequestDTO.getCustomerUuid(), accountRequestDTO.getBranchUuid());

		Account account = accountMapper.toEntity(accountRequestDTO);
		account.setBranch(branchService.getEntity(accountRequestDTO.getBranchUuid()));
		account.setCustomer(customerService.getEntity(accountRequestDTO.getCustomerUuid()));
		if (!account.getCustomer().getKycStatus().equals(KycStatus.VERIFIED)) {
			log.debug("Account not verified");
			throw new ValidationException(messageByLocaleService.getMessage("account.error.kycNotVerified", null));
		}

		// Generate a unique 15-digit account number
		String accountNo = Accounts.accountNumberGenerator();
		while (existsByAccountNo(accountNo)) {
			log.debug("Account number collision detected; regenerating account number");
			accountNo = Accounts.accountNumberGenerator();
		}
		account.setAccountNo(accountNo);

		Account savedAccount = accountRepository.save(account);
		log.info("Account created successfully with UUID: {}", savedAccount.getUuid());

		return accountMapper.toDto(savedAccount);
	}

	/**
	 * Retrieves an account response DTO by its public UUID.
	 *
	 * @param uuid public UUID of the account
	 * @return matching {@link AccountResponseDTO}
	 * @throws NotFoundException if no account is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public AccountResponseDTO get(UUID uuid) throws NotFoundException {
		log.debug("Fetching account DTO for UUID: {}", uuid);
		return accountMapper.toDto(getEntity(uuid));
	}

	/**
	 * Retrieves the managed {@link Account} entity by its public UUID.
	 *
	 * @param uuid public UUID of the account
	 * @return managed {@link Account} entity
	 * @throws NotFoundException if no account is found for the given UUID
	 */
	@Override
	@Transactional(readOnly = true)
	public Account getEntity(UUID uuid) throws NotFoundException {
		log.debug("Fetching account entity for UUID: {}", uuid);
		return accountRepository.findByUuid(uuid).orElseThrow(() -> {
			log.warn("Account not found with UUID: {}", uuid);
			return new NotFoundException(
					messageByLocaleService.getMessage("account.error.notFound", new Object[] { uuid }));
		});
	}

	/**
	 * Retrieves a paginated and sorted list of accounts.
	 *
	 * @param pageNo   zero-based page index
	 * @param pageSize number of records per page
	 * @param sortBy   field name to sort by
	 * @param sortDir  sort direction ("asc" or "desc")
	 * @return list of {@link AccountResponseDTO} for the requested page
	 */
	@Override
	@Transactional(readOnly = true)
	public List<AccountResponseDTO> get(int pageNo, int pageSize, String sortBy, String sortDir) {
		log.debug("Fetching accounts - page: {}, size: {}, sortBy: {}, direction: {}", pageNo, pageSize, sortBy,
				sortDir);

		Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		List<Account> accounts = accountRepository.findAll(pageable).getContent();
		log.debug("Retrieved {} account records", accounts.size());

		return accountMapper.toDtoList(accounts);
	}

	/**
	 * Deletes an existing account by its public UUID.
	 *
	 * @param uuid public UUID of the account to delete
	 * @throws NotFoundException if no account exists with the given UUID
	 */
	@Override
	@Transactional
	public void delete(UUID uuid) throws NotFoundException {
		log.info("Deleting account with UUID: {}", uuid);

		Account account = getEntity(uuid);
		accountRepository.delete(account);

		log.info("Account deleted successfully with UUID: {}", uuid);
	}

	/**
	 * Checks whether an account exists for the given account number.
	 *
	 * @param accountNo account number to verify
	 * @return {@code true} if an account exists with the given number,
	 *         {@code false} otherwise
	 */
	@Override
	@Transactional(readOnly = true)
	public boolean existsByAccountNo(String accountNo) {
		log.debug("Checking existence of account by account number");
		return accountRepository.existsByAccountNo(accountNo);
	}
}