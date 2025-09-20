package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoAccount;
import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoCustomer;
import com.efecandonmez.dto.DtoCustomerIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Account;
import com.efecandonmez.model.Address;
import com.efecandonmez.model.Customer;
import com.efecandonmez.repository.AccountRepository;
import com.efecandonmez.repository.AddressRepository;
import com.efecandonmez.repository.CustomerRepository;
import com.efecandonmez.service.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService{
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private AccountRepository accountRepository;
	
	private Customer createaCustomer(DtoCustomerIU dtoCustomerIU) {
		Optional<Address> optAddress= addressRepository.findById(dtoCustomerIU.getAddressId());
		if(optAddress.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAddressId().toString()));
		}
		Optional<Account> optAccount= accountRepository.findById(dtoCustomerIU.getAccountId());
		
		if(optAccount.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAccountId().toString()));
		}
		
		
		Customer customer=new Customer();
		customer.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoCustomerIU, customer);

		customer.setAccount(optAccount.get());
		customer.setAddress(optAddress.get());
		return customer;
		
	}

	@Override
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
		DtoAddress dtoAddress= new DtoAddress();
		DtoAccount dtoAccount= new DtoAccount();
		DtoCustomer dtoCustomer= new DtoCustomer();
		
		Customer customer= customerRepository.save(createaCustomer(dtoCustomerIU));
		
		BeanUtils.copyProperties(customer.getAccount(), dtoAccount);
		BeanUtils.copyProperties(customer.getAddress(), dtoAddress);
		
		dtoCustomer.setAccount(dtoAccount);
		dtoCustomer.setAddress(dtoAddress);

		BeanUtils.copyProperties(customer, dtoCustomer);
		return dtoCustomer;
	}

	@Override
	public DtoCustomer findById(Long id) {
		Optional<Customer> opt = customerRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		Customer customer = opt.get();
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		DtoAccount dtoAccount = new DtoAccount();
		BeanUtils.copyProperties(customer, dtoCustomer);
		BeanUtils.copyProperties(customer.getAddress(), dtoAddress);
		BeanUtils.copyProperties(customer.getAccount(), dtoAccount);
		dtoCustomer.setAddress(dtoAddress);
		dtoCustomer.setAccount(dtoAccount);
		return dtoCustomer;
	}

	@Override
	public List<DtoCustomer> findAll() {
		return customerRepository.findAll().stream().map(customer -> {
			DtoCustomer dtoCustomer = new DtoCustomer();
			DtoAddress dtoAddress = new DtoAddress();
			DtoAccount dtoAccount = new DtoAccount();
			BeanUtils.copyProperties(customer, dtoCustomer);
			BeanUtils.copyProperties(customer.getAddress(), dtoAddress);
			BeanUtils.copyProperties(customer.getAccount(), dtoAccount);
			dtoCustomer.setAddress(dtoAddress);
			dtoCustomer.setAccount(dtoAccount);
			return dtoCustomer;
		}).toList();
	}

	@Override
	public DtoCustomer update(DtoCustomerIU dtoCustomerIU) {
		if(dtoCustomerIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<Customer> opt = customerRepository.findById(dtoCustomerIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getId().toString()));
		}
		Customer customer = opt.get();
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		Customer saved = customerRepository.save(customer);
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		DtoAccount dtoAccount = new DtoAccount();
		BeanUtils.copyProperties(saved, dtoCustomer);
		BeanUtils.copyProperties(saved.getAddress(), dtoAddress);
		BeanUtils.copyProperties(saved.getAccount(), dtoAccount);
		dtoCustomer.setAddress(dtoAddress);
		dtoCustomer.setAccount(dtoAccount);
		return dtoCustomer;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Customer> opt = customerRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		customerRepository.deleteById(id);
	}

}
