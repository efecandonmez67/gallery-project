package com.efecandonmez.service;

import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoAddressIU;
import java.util.List;

public interface IAddressService {
	
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);

	public DtoAddress findById(Long id);

	public List<DtoAddress> findAll();

	public DtoAddress update(DtoAddressIU dtoAddressIU);

	public void deleteById(Long id);

}
