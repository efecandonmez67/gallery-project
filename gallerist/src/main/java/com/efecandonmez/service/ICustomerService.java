package com.efecandonmez.service;

import com.efecandonmez.dto.DtoCustomer;
import com.efecandonmez.dto.DtoCustomerIU;
import java.util.List;

public interface ICustomerService {
	
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);

	public DtoCustomer findById(Long id);

	public List<DtoCustomer> findAll();

	public DtoCustomer update(DtoCustomerIU dtoCustomerIU);

	public void deleteById(Long id);

}
