package com.bank.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.bank.dto.customer.CustomerRequestDTO;
import com.bank.dto.customer.CustomerResponseDTO;
import com.bank.dto.customer.CustomerUpdateDTO;
import com.bank.model.Customer;

@Component
public class CustomerMapper {
	public Customer toEntity(CustomerRequestDTO customerRequestDTO) {
		Customer customer = new Customer();
		BeanUtils.copyProperties(customerRequestDTO, customer);
		return customer;
	}

	public Customer toEntity(CustomerUpdateDTO customerUpdateDTO) {
		Customer customer = new Customer();
		BeanUtils.copyProperties(customerUpdateDTO, customer);
		return customer;
	}

	public CustomerResponseDTO toDto(Customer customer) {
		CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
		BeanUtils.copyProperties(customer, customerResponseDTO);
		return customerResponseDTO;
	}

	public List<CustomerResponseDTO> toDtoList(List<Customer> customers) {
		return customers.stream().map(this::toDto).toList();
	}
}
