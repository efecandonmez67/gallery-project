package com.efecandonmez.service;

import com.efecandonmez.dto.DtoAccount;
import com.efecandonmez.dto.DtoAccountIU;
import java.util.List;

public interface IAccountService {
	
	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);

	public DtoAccount findById(Long id);

	public List<DtoAccount> findAll();

	public DtoAccount update(DtoAccountIU dtoAccountIU);

	public void deleteById(Long id);

}
