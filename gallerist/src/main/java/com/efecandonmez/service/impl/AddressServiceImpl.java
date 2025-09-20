package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoAddressIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Address;
import com.efecandonmez.repository.AddressRepository;
import com.efecandonmez.service.IAddressService;

@Service
public class AddressServiceImpl implements IAddressService {
	
	@Autowired
	public AddressRepository addressRepository;
	
	private Address createAddress(DtoAddressIU dtoAddressIU) {
		Address address= new Address();
		address.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAddressIU, address);
		return address;
	}

	@Override
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU) {
		DtoAddress dtoAddress=new DtoAddress();
		Address address= addressRepository.save(createAddress(dtoAddressIU));
		BeanUtils.copyProperties(address, dtoAddress);
		return dtoAddress;
	}

	@Override
	public DtoAddress findById(Long id) {
		Optional<Address> opt = addressRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		DtoAddress dto = new DtoAddress();
		BeanUtils.copyProperties(opt.get(), dto);
		return dto;
	}

	@Override
	public List<DtoAddress> findAll() {
		return addressRepository.findAll().stream().map(entity -> {
			DtoAddress dto = new DtoAddress();
			BeanUtils.copyProperties(entity, dto);
			return dto;
		}).toList();
	}

	@Override
	public DtoAddress update(DtoAddressIU dtoAddressIU) {
		if(dtoAddressIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<Address> opt = addressRepository.findById(dtoAddressIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoAddressIU.getId().toString()));
		}
		Address address = opt.get();
		BeanUtils.copyProperties(dtoAddressIU, address);
		Address saved = addressRepository.save(address);
		DtoAddress dto = new DtoAddress();
		BeanUtils.copyProperties(saved, dto);
		return dto;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Address> opt = addressRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		addressRepository.deleteById(id);
	}

	 
}
