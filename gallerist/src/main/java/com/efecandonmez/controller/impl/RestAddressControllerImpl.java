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

import com.efecandonmez.controller.IRestAddressController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoAddressIU;
import com.efecandonmez.service.IAddressService;
import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/address")
public class RestAddressControllerImpl extends RestBaseController implements IRestAddressController{
	
	@Autowired
	private IAddressService addressService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
			
		return ok(addressService.saveAddress(dtoAddressIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoAddress> getAddress(@PathVariable("id") Long id) {
		return ok(addressService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoAddress>> getAllAddresses() {
		return ok(addressService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoAddress> updateAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
		return ok(addressService.update(dtoAddressIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteAddress(@PathVariable("id") Long id) {
		addressService.deleteById(id);
		return ok(null);
	}
	
	

}
