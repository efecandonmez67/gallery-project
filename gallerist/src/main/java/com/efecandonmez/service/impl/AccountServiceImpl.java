package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoAccount;
import com.efecandonmez.dto.DtoAccountIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Account;
import com.efecandonmez.repository.AccountRepository;
import com.efecandonmez.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService{
	
	@Autowired
	private AccountRepository accountRepository;
	
	private Account createAccount(DtoAccountIU dtoAccountIU) {
		Account account= new Account();
		account.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAccountIU, account);
		return account;
	}

	@Override
	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
		DtoAccount dtoAccount= new DtoAccount();
		
		Account account= accountRepository.save(createAccount(dtoAccountIU));
		BeanUtils.copyProperties(account, dtoAccount);
		return dtoAccount;
		
		
		
	}

	@Override
	public DtoAccount findById(Long id) {
		Optional<Account> opt = accountRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		DtoAccount dto = new DtoAccount();
		BeanUtils.copyProperties(opt.get(), dto);
		return dto;
	}

	@Override
	public List<DtoAccount> findAll() {
		return accountRepository.findAll().stream().map(entity -> {
			DtoAccount dto = new DtoAccount();
			BeanUtils.copyProperties(entity, dto);
			return dto;
		}).toList();
	}

	@Override
	public DtoAccount update(DtoAccountIU dtoAccountIU) {
		if(dtoAccountIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<Account> opt = accountRepository.findById(dtoAccountIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoAccountIU.getId().toString()));
		}
		Account account = opt.get();
		BeanUtils.copyProperties(dtoAccountIU, account);
		Account saved = accountRepository.save(account);
		DtoAccount dto = new DtoAccount();
		BeanUtils.copyProperties(saved, dto);
		return dto;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Account> opt = accountRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		accountRepository.deleteById(id);
	}

}
