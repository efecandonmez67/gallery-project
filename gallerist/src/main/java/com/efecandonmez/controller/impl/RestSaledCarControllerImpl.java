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

import com.efecandonmez.controller.IRestSaledCarController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoSaledCar;
import com.efecandonmez.dto.DtoSaledCarIU;
import com.efecandonmez.service.ISaledCarService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/rest/api/saled-car")
public class RestSaledCarControllerImpl extends RestBaseController implements IRestSaledCarController{
	
	@Autowired
	private ISaledCarService saledCarService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoSaledCar> buyCar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU) {
	    return ok(saledCarService.buyCar(dtoSaledCarIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoSaledCar> getSaledCar(@PathVariable("id") Long id) {
		return ok(saledCarService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoSaledCar>> getAllSaledCars() {
		return ok(saledCarService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoSaledCar> updateSaledCar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU) {
		return ok(saledCarService.update(dtoSaledCarIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteSaledCar(@PathVariable("id") Long id) {
		saledCarService.deleteById(id);
		return ok(null);
	}

}
