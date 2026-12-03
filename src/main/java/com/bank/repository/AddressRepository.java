package com.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
