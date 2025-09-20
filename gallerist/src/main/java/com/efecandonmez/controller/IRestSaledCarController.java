package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoSaledCar;
import com.efecandonmez.dto.DtoSaledCarIU;
import java.util.List;

public interface IRestSaledCarController {
	
	public RootEntity<DtoSaledCar> buyCar(DtoSaledCarIU dtoSaledCarIU);

	public RootEntity<DtoSaledCar> getSaledCar(Long id);

	public RootEntity<List<DtoSaledCar>> getAllSaledCars();

	public RootEntity<DtoSaledCar> updateSaledCar(DtoSaledCarIU dtoSaledCarIU);

	public RootEntity<Void> deleteSaledCar(Long id);

}
