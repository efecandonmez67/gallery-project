package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoAddressIU;
import java.util.List;

public interface IRestAddressController {
	
	public RootEntity<DtoAddress> saveAddress(DtoAddressIU dtoAddressIU);

	public RootEntity<DtoAddress> getAddress(Long id);

	public RootEntity<List<DtoAddress>> getAllAddresses();

	public RootEntity<DtoAddress> updateAddress(DtoAddressIU dtoAddressIU);

	public RootEntity<Void> deleteAddress(Long id);

}
