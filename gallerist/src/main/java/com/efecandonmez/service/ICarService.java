package com.efecandonmez.service;

import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoCarIU;
import java.util.List;

public interface ICarService {
	
	public DtoCar saveCar(DtoCarIU dtoCarIU);

	public DtoCar findById(Long id);

	public List<DtoCar> findAll();

	public DtoCar update(DtoCarIU dtoCarIU);

	public void deleteById(Long id);

}
