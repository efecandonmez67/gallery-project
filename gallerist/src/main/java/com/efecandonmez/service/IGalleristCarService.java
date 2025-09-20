package com.efecandonmez.service;

import com.efecandonmez.dto.DtoGalleristCar;
import com.efecandonmez.dto.DtoGalleristCarIU;
import java.util.List;

public interface IGalleristCarService {
	
	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);

	public DtoGalleristCar findById(Long id);

	public List<DtoGalleristCar> findAll();

	public DtoGalleristCar update(DtoGalleristCarIU dtoGalleristCarIU);

	public void deleteById(Long id);

}
