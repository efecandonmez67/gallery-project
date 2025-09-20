package com.efecandonmez.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoCarIU;
import com.efecandonmez.exception.BaseException;
import com.efecandonmez.exception.ErrorMessage;
import com.efecandonmez.exception.MessageType;
import com.efecandonmez.model.Car;
import com.efecandonmez.repository.CarRepository;
import com.efecandonmez.service.ICarService;

@Service
public class CarServiceImpl implements ICarService{
	
	@Autowired
	private CarRepository carRepository;
	
	private Car createCar(DtoCarIU dtoCarIU) {
		Car car=new Car();
		car.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoCarIU, car);
		return car;
	}

	@Override
	public DtoCar saveCar(DtoCarIU dtoCarIU) {
		DtoCar dtoCar= new DtoCar();
		Car car= carRepository.save(createCar(dtoCarIU));
		BeanUtils.copyProperties(car, dtoCar);
		return dtoCar;
	}

	@Override
	public DtoCar findById(Long id) {
		Optional<Car> opt = carRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		DtoCar dto = new DtoCar();
		BeanUtils.copyProperties(opt.get(), dto);
		return dto;
	}

	@Override
	public List<DtoCar> findAll() {
		return carRepository.findAll().stream().map(entity -> {
			DtoCar dto = new DtoCar();
			BeanUtils.copyProperties(entity, dto);
			return dto;
		}).toList();
	}

	@Override
	public DtoCar update(DtoCarIU dtoCarIU) {
		if(dtoCarIU.getId() == null) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, "null"));
		}
		Optional<Car> opt = carRepository.findById(dtoCarIU.getId());
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, dtoCarIU.getId().toString()));
		}
		Car car = opt.get();
		BeanUtils.copyProperties(dtoCarIU, car);
		Car saved = carRepository.save(car);
		DtoCar dto = new DtoCar();
		BeanUtils.copyProperties(saved, dto);
		return dto;
	}

	@Override
	public void deleteById(Long id) {
		Optional<Car> opt = carRepository.findById(id);
		if(opt.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		carRepository.deleteById(id);
	}

}
