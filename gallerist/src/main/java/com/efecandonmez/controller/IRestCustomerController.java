package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoCustomer;
import com.efecandonmez.dto.DtoCustomerIU;
import java.util.List;

public interface IRestCustomerController {
	
	public RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);

	public RootEntity<DtoCustomer> getCustomer(Long id);

	public RootEntity<List<DtoCustomer>> getAllCustomers();

	public RootEntity<DtoCustomer> updateCustomer(DtoCustomerIU dtoCustomerIU);

	public RootEntity<Void> deleteCustomer(Long id);

}
