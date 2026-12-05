package com.bank.mapper;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import com.bank.dto.address.AddressRequestDTO;
import com.bank.dto.address.AddressResponseDTO;
import com.bank.dto.address.AddressUpdateDTO;
import com.bank.model.Address;

import lombok.Data;

@Component
@Data
public class AddressMapper {
	public Address toEntity(AddressRequestDTO addressRequestDTO) {
		Address address = new Address();
		BeanUtils.copyProperties(addressRequestDTO, address);
		return address;
	}

	public Address toEntity(AddressUpdateDTO addressUpdateDTO) {
		Address address = new Address();
		BeanUtils.copyProperties(addressUpdateDTO, address);
		return address;
	}

	public AddressResponseDTO toDto(Address address) {
		AddressResponseDTO addressResponseDTO = new AddressResponseDTO();
		BeanUtils.copyProperties(address, addressResponseDTO);
		return addressResponseDTO;
	}

	public List<AddressResponseDTO> toDtoList(List<Address> addresses) {
		return addresses.stream().map(this::toDto).toList();
	}
}
