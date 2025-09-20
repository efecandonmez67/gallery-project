package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoAddress;
import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoGalleristCar;
import com.efecandonmez.dto.DtoGalleristCarIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Car;
import com.efecandonmez.model.Gallerist;
import com.efecandonmez.model.GalleristCar;
import com.efecandonmez.repository.CarRepository;
import com.efecandonmez.repository.GalleristCarRepository;
import com.efecandonmez.repository.GalleristRepository;
import com.efecandonmez.service.IGalleristCarService;

@Service
public class GalleristCarServiceImpl implements IGalleristCarService{
	
	@Autowired
	private GalleristCarRepository galleristCarRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	 @Autowired
	 private CarRepository carRepository;
	
	
	private GalleristCar createaGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		Optional<Gallerist> optGallerist= galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
		if(optGallerist.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getGalleristId().toString()));
		}
		
		Optional<Car> optCar= carRepository.findById(dtoGalleristCarIU.getCarId());
		if(optCar.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getGalleristId().toString()));
		}
		
		GalleristCar galleristCar= new GalleristCar();
		galleristCar.setCreateTime(new Date());
		galleristCar.setCar(optCar.get());
		galleristCar.setGallerist(optGallerist.get());
		return galleristCar;
	}
	
	
	@Override
	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		DtoGalleristCar dtoGalleristCar= new DtoGalleristCar();
		DtoGallerist dtoGallerist= new DtoGallerist();
		DtoCar dtoCar=new DtoCar();
		DtoAddress dtoAddress= new DtoAddress();
		
		GalleristCar galleristCar= galleristCarRepository.save(createaGalleristCar(dtoGalleristCarIU));
		
		
		BeanUtils.copyProperties(galleristCar, dtoGalleristCar);
		BeanUtils.copyProperties(galleristCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(galleristCar.getGallerist().getAddress(), dtoAddress);
		BeanUtils.copyProperties(galleristCar.getCar(), dtoCar);
		
		dtoGallerist.setAddress(dtoAddress);
		dtoGalleristCar.setCar(dtoCar);
		dtoGalleristCar.setGallerist(dtoGallerist);
		
		return dtoGalleristCar;
	}

	@Override
	public DtoGalleristCar findById(Long id) {
		Optional<GalleristCar> opt = galleristCarRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		GalleristCar galleristCar = opt.get();
		DtoGalleristCar dto = new DtoGalleristCar();
		DtoGallerist dtoGallerist= new DtoGallerist();
		DtoAddress dtoAddress= new DtoAddress();
		DtoCar dtoCar= new DtoCar();
		BeanUtils.copyProperties(galleristCar, dto);
		BeanUtils.copyProperties(galleristCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(galleristCar.getGallerist().getAddress(), dtoAddress);
		BeanUtils.copyProperties(galleristCar.getCar(), dtoCar);
		dtoGallerist.setAddress(dtoAddress);
		dto.setGallerist(dtoGallerist);
		dto.setCar(dtoCar);
		return dto;
	}

	@Override
	public List<DtoGalleristCar> findAll() {
		return galleristCarRepository.findAll().stream().map(galleristCar -> {
			DtoGalleristCar dto = new DtoGalleristCar();
			DtoGallerist dtoGallerist= new DtoGallerist();
			DtoAddress dtoAddress= new DtoAddress();
			DtoCar dtoCar= new DtoCar();
			BeanUtils.copyProperties(galleristCar, dto);
			BeanUtils.copyProperties(galleristCar.getGallerist(), dtoGallerist);
			BeanUtils.copyProperties(galleristCar.getGallerist().getAddress(), dtoAddress);
			BeanUtils.copyProperties(galleristCar.getCar(), dtoCar);
			dtoGallerist.setAddress(dtoAddress);
			dto.setGallerist(dtoGallerist);
			dto.setCar(dtoCar);
			return dto;
		}).toList();
	}

	@Override
	public DtoGalleristCar update(DtoGalleristCarIU dtoGalleristCarIU) {
		if(dtoGalleristCarIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<GalleristCar> opt = galleristCarRepository.findById(dtoGalleristCarIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getId().toString()));
		}
		GalleristCar galleristCar = opt.get();
		// For GalleristCar, update relations if needed
		Optional<Gallerist> optGallerist= galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
		if(optGallerist.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getGalleristId().toString()));
		}
		Optional<Car> optCar= carRepository.findById(dtoGalleristCarIU.getCarId());
		if(optCar.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getCarId().toString()));
		}
		galleristCar.setGallerist(optGallerist.get());
		galleristCar.setCar(optCar.get());
		GalleristCar saved = galleristCarRepository.save(galleristCar);
		DtoGalleristCar dto = new DtoGalleristCar();
		DtoGallerist dtoGallerist= new DtoGallerist();
		DtoAddress dtoAddress= new DtoAddress();
		DtoCar dtoCar= new DtoCar();
		BeanUtils.copyProperties(saved, dto);
		BeanUtils.copyProperties(saved.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(saved.getGallerist().getAddress(), dtoAddress);
		BeanUtils.copyProperties(saved.getCar(), dtoCar);
		dtoGallerist.setAddress(dtoAddress);
		dto.setGallerist(dtoGallerist);
		dto.setCar(dtoCar);
		return dto;
	}

	@Override
	public void deleteById(Long id) {
		Optional<GalleristCar> opt = galleristCarRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		galleristCarRepository.deleteById(id);
	}

	
}
