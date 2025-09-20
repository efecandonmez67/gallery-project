package com.efecandonmez.controller;

import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoGalleristIU;
import java.util.List;

public interface IRestGalleristController {
	
	public RootEntity<DtoGallerist> saveGallerist(DtoGalleristIU dtoGalleristIU);

	public RootEntity<DtoGallerist> getGallerist(Long id);

	public RootEntity<List<DtoGallerist>> getAllGallerists();

	public RootEntity<DtoGallerist> updateGallerist(DtoGalleristIU dtoGalleristIU);

	public RootEntity<Void> deleteGallerist(Long id);

}
