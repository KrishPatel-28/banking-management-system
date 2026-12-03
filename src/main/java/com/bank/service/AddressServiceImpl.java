package com.bank.service;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.bank.dto.AddressRequestDTO;
import com.bank.dto.AddressResponseDTO;
import com.bank.exception.NotFoundException;
import com.bank.locale.MessageByLocaleService;
import com.bank.mapper.AddressMapper;
import com.bank.model.Address;
import com.bank.repository.AddressRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class AddressServiceImpl implements AddressService {
	private final AddressRepository addressRepository;
	private final AddressMapper addressMapper;
	private final MessageByLocaleService messageByLocaleService;

	@Override
	public AddressResponseDTO create(AddressRequestDTO addressRequestDTO) {
		return addressMapper.toDto(addressRepository.save(addressMapper.toEntity(addressRequestDTO)));
	}

	@Override
	public AddressResponseDTO getAddress(UUID uuid) throws NotFoundException {
		return addressMapper.toDto(addressRepository.getByUuid(uuid).orElseThrow(() -> new NotFoundException(
				messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid }))));
	}

	@Override
	public Address getAddressEntity(UUID uuid) throws NotFoundException {
		return addressRepository.getByUuid(uuid).orElseThrow(() -> new NotFoundException(
				messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid })));
	}

	@Override
	public List<AddressResponseDTO> getAddress(int pageNo, int pageSize, String sortBy, String sortDirection) {
		Sort sort = null;
		if (sortDirection.equalsIgnoreCase("desc")) {
			sort = Sort.by(sortBy).descending();
		} else {
			sort = Sort.by(sortBy).ascending();
		}
		sort = Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

		return addressMapper.toDtoList(addressRepository.findAll(pageable).getContent());
	}

	@Override
	public void deleteAddress(UUID uuid) throws NotFoundException {
		Address address = addressRepository.findByUuid(uuid).orElseThrow(() -> new NotFoundException(
				messageByLocaleService.getMessage("address.error.notFound", new Object[] { uuid })));

		addressRepository.delete(address);
	}

	@Override
	public boolean existsByUuid(UUID uuid) {
		return addressRepository.existsByUuid(uuid);
	}
}
