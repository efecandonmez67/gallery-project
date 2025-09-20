package com.efecandonmez.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoGalleristCarIU {
	
	private Long id;
	
	@NotNull
	private Long galleristId;
	
	@NotNull
	private Long carId;
	

}
