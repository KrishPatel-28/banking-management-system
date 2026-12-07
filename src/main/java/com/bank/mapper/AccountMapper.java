package com.bank.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.bank.dto.account.AccountRequestDTO;
import com.bank.dto.account.AccountResponseDTO;
import com.bank.model.Account;

@Component
public class AccountMapper {
	public Account toEntity(AccountRequestDTO accountRequestDTO) {
		Account account = new Account();
		account.setAccountType(accountRequestDTO.getAccountType());
		return account;
	}

	public AccountResponseDTO toDto(Account account) {
		AccountResponseDTO accountResponseDTO = new AccountResponseDTO();
		BeanUtils.copyProperties(account, accountResponseDTO);

		accountResponseDTO.setBranchUuid(account.getBranch().getUuid());
		accountResponseDTO.setCustomerUuid(account.getCustomer().getUuid());

		return accountResponseDTO;
	}

	public List<AccountResponseDTO> toDtoList(List<Account> accounts) {
		return accounts.stream().map(this::toDto).toList();
	}
}
