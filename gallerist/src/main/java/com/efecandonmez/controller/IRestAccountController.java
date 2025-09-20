package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoAccount;
import com.efecandonmez.dto.DtoAccountIU;
import java.util.List;

public interface IRestAccountController {
	
	RootEntity<DtoAccount> saveAcccount(DtoAccountIU dtoAccountIU);

	RootEntity<DtoAccount> getAccount(Long id);

	RootEntity<List<DtoAccount>> getAllAccounts();

	RootEntity<DtoAccount> updateAccount(DtoAccountIU dtoAccountIU);

	RootEntity<Void> deleteAccount(Long id);

}
