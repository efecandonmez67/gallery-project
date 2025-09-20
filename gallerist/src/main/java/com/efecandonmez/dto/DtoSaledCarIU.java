package com.efecandonmez.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoSaledCarIU {

	private Long id;

	@NotNull
	private Long customerId;
	
	@NotNull
	private Long carId;
	
	@NotNull
	private Long galleristId;
}
