package com.efecandonmez.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efecandonmez.controller.IRestGalleristCarController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoGalleristCar;
import com.efecandonmez.dto.DtoGalleristCarIU;
import com.efecandonmez.service.IGalleristCarService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/rest/api/gallerist-car")
public class RestGalleristCarControllerImpl extends RestBaseController implements IRestGalleristCarController{
	
	@Autowired 
	private IGalleristCarService galleristCarService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoGalleristCar> saveGalleristCar(@Valid @RequestBody DtoGalleristCarIU dtoGalleristCarIU) {
		return ok(galleristCarService.saveGalleristCar(dtoGalleristCarIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoGalleristCar> getGalleristCar(@PathVariable("id") Long id) {
		return ok(galleristCarService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoGalleristCar>> getAllGalleristCars() {
		return ok(galleristCarService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoGalleristCar> updateGalleristCar(@Valid @RequestBody DtoGalleristCarIU dtoGalleristCarIU) {
		return ok(galleristCarService.update(dtoGalleristCarIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteGalleristCar(@PathVariable("id") Long id) {
		galleristCarService.deleteById(id);
		return ok(null);
	}
}
