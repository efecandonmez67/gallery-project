package com.efecandonmez.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efecandonmez.controller.IRestCustomerController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoCustomer;
import com.efecandonmez.dto.DtoCustomerIU;
import com.efecandonmez.service.ICustomerService;
import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/customer")
public class RestCustomerControllerImpl extends RestBaseController implements IRestCustomerController{
	
	@Autowired
	private ICustomerService customerService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoCustomer> saveCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU) {
		
		return ok(customerService.saveCustomer(dtoCustomerIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoCustomer> getCustomer(@PathVariable("id") Long id) {
		return ok(customerService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoCustomer>> getAllCustomers() {
		return ok(customerService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoCustomer> updateCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU) {
		return ok(customerService.update(dtoCustomerIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteCustomer(@PathVariable("id") Long id) {
		customerService.deleteById(id);
		return ok(null);
	}

}
