package com.efecandonmez.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoSaledCar extends DtoBase{

	private DtoCar car;
	
	private DtoGallerist gallerist;
	
	private DtoCustomer customer;
}
