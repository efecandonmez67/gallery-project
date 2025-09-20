package com.efecandonmez.service;

import com.efecandonmez.dto.DtoSaledCar;
import com.efecandonmez.dto.DtoSaledCarIU;
import java.util.List;

public interface ISaledCarService {
	
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);

	public DtoSaledCar findById(Long id);

	public List<DtoSaledCar> findAll();

	public DtoSaledCar update(DtoSaledCarIU dtoSaledCarIU);

	public void deleteById(Long id);

}
