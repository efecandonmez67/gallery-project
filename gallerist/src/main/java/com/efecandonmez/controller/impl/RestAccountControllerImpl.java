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

import com.efecandonmez.controller.IRestAccountController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoAccount;
import com.efecandonmez.dto.DtoAccountIU;
import com.efecandonmez.service.IAccountService;
import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/account")
public class RestAccountControllerImpl extends RestBaseController implements IRestAccountController{
	
	@Autowired
	private IAccountService accountService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoAccount> saveAcccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {
			
		return ok(accountService.saveAccount(dtoAccountIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoAccount> getAccount(@PathVariable("id") Long id) {
		return ok(accountService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoAccount>> getAllAccounts() {
		return ok(accountService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoAccount> updateAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {
		return ok(accountService.update(dtoAccountIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteAccount(@PathVariable("id") Long id) {
		accountService.deleteById(id);
		return ok(null);
	}

}
