package com.efecandonmez.service;

import com.efecandonmez.dto.DtoGallerist;
import com.efecandonmez.dto.DtoGalleristIU;
import java.util.List;

public interface IGalleristService {
	
	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU);

	public DtoGallerist findById(Long id);

	public List<DtoGallerist> findAll();

	public DtoGallerist update(DtoGalleristIU dtoGalleristIU);

	public void deleteById(Long id);

}
