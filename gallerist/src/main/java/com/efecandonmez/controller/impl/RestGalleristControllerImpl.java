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

import com.efecandonmez.controller.IRestGalleristController;
import com.efecandonmez.controller.RestBaseController;
import com.efecandonmez.controller.RootEntity;
import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoGalleristIU;
import com.efecandonmez.service.IGalleristService;
import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/gallerist")
public class RestGalleristControllerImpl extends RestBaseController implements IRestGalleristController{
	
	@Autowired
	private IGalleristService galleristService;

	@PostMapping("/save")
	@Override
	public RootEntity<DtoGallerist> saveGallerist(@Valid @RequestBody DtoGalleristIU dtoGalleristIU) {
		return ok(galleristService.saveGallerist(dtoGalleristIU));
	}

	@GetMapping("/get/{id}")
	@Override
	public RootEntity<DtoGallerist> getGallerist(@PathVariable("id") Long id) {
		return ok(galleristService.findById(id));
	}

	@GetMapping("/getAll")
	@Override
	public RootEntity<List<DtoGallerist>> getAllGallerists() {
		return ok(galleristService.findAll());
	}

	@PutMapping("/update")
	@Override
	public RootEntity<DtoGallerist> updateGallerist(@Valid @RequestBody DtoGalleristIU dtoGalleristIU) {
		return ok(galleristService.update(dtoGalleristIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteGallerist(@PathVariable("id") Long id) {
		galleristService.deleteById(id);
		return ok(null);
	}

}
