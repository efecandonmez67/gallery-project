package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoGalleristCar;
import com.efecandonmez.dto.DtoGalleristCarIU;
import java.util.List;

public interface IRestGalleristCarController {
	
	public RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);

	public RootEntity<DtoGalleristCar> getGalleristCar(Long id);

	public RootEntity<List<DtoGalleristCar>> getAllGalleristCars();

	public RootEntity<DtoGalleristCar> updateGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);

	public RootEntity<Void> deleteGalleristCar(Long id);

}
