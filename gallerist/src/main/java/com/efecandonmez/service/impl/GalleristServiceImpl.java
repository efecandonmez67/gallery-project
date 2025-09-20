package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoGalleristIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Address;
import com.efecandonmez.model.Gallerist;
import com.efecandonmez.repository.AddressRepository;
import com.efecandonmez.repository.GalleristRepository;
import com.efecandonmez.service.IGalleristService;

@Service
public class GalleristServiceImpl implements IGalleristService{
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	private Gallerist createaGallerist(DtoGalleristIU dtoGalleristIU) {
		Optional<Address> optAddress= addressRepository.findById(dtoGalleristIU.getAddressId());
		if(optAddress.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristIU.getAddressId().toString()));
		}
		
		Gallerist gallerist= new Gallerist();
		gallerist.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoGalleristIU, gallerist);
		gallerist.setAddress(optAddress.get());
		
		return gallerist;
		
	}

	@Override
	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
		DtoAddress dtoAddress= new DtoAddress();
		DtoGallerist dtoGallerist= new DtoGallerist();
		
	    Gallerist gallerist= galleristRepository.save(createaGallerist(dtoGalleristIU));
	    
	    BeanUtils.copyProperties(gallerist.getAddress(), dtoAddress);
	    BeanUtils.copyProperties(gallerist, dtoGallerist);
	    dtoGallerist.setAddress(dtoAddress);

		return dtoGallerist;
	}

	@Override
	public DtoGallerist findById(Long id) {
		Optional<Gallerist> opt = galleristRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		Gallerist gallerist = opt.get();
		DtoGallerist dto = new DtoGallerist();
		DtoAddress dtoAddress = new DtoAddress();
		BeanUtils.copyProperties(gallerist, dto);
		BeanUtils.copyProperties(gallerist.getAddress(), dtoAddress);
		dto.setAddress(dtoAddress);
		return dto;
	}

	@Override
	public List<DtoGallerist> findAll() {
		return galleristRepository.findAll().stream().map(entity -> {
			DtoGallerist dto = new DtoGallerist();
			DtoAddress dtoAddress = new DtoAddress();
			BeanUtils.copyProperties(entity, dto);
			BeanUtils.copyProperties(entity.getAddress(), dtoAddress);
			dto.setAddress(dtoAddress);
			return dto;
		}).toList();
	}

	@Override
	public DtoGallerist update(DtoGalleristIU dtoGalleristIU) {
		if(dtoGalleristIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<Gallerist> opt = galleristRepository.findById(dtoGalleristIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristIU.getId().toString()));
		}
		Gallerist gallerist = opt.get();
		BeanUtils.copyProperties(dtoGalleristIU, gallerist);
		Gallerist saved = galleristRepository.save(gallerist);
		DtoGallerist dto = new DtoGallerist();
		DtoAddress dtoAddress = new DtoAddress();
		BeanUtils.copyProperties(saved, dto);
		BeanUtils.copyProperties(saved.getAddress(), dtoAddress);
		dto.setAddress(dtoAddress);
		return dto;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Gallerist> opt = galleristRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		galleristRepository.deleteById(id);
	}

}
