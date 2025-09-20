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

import com.efecandonmez.controller.IRestCarController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoCar;
import com.efecandonmez.dto.DtoCarIU;
import com.efecandonmez.service.ICarService;
import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/car")
public class RestCarControllerImpl extends RestBaseController implements IRestCarController {
	
	@Autowired
	private ICarService carService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU) {
		return ok(carService.saveCar(dtoCarIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoCar> getCar(@PathVariable("id") Long id) {
		return ok(carService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoCar>> getAllCars() {
		return ok(carService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoCar> updateCar(@Valid @RequestBody DtoCarIU dtoCarIU) {
		return ok(carService.update(dtoCarIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteCar(@PathVariable("id") Long id) {
		carService.deleteById(id);
		return ok(null);
	}

}
