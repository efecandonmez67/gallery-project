package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoCarIU;
import java.util.List;

public interface IRestCarController {
	
	public RootEntity<DtoCar> saveCar(DtoCarIU dtoCarIU);

	public RootEntity<DtoCar> getCar(Long id);

	public RootEntity<List<DtoCar>> getAllCars();

	public RootEntity<DtoCar> updateCar(DtoCarIU dtoCarIU);

	public RootEntity<Void> deleteCar(Long id);

}
