package com.efecandonmez.dto;

import java.math.BigDecimal;

import com.efecandonmez.enums.CarStatusType;
import com.efecandonmez.enums.CurrencyType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoCarIU {
	
	private Long id;
	
	
	private String plate;
	
	private String brand;
	
	private String model;
	
	private Integer productionYear;
	
	private BigDecimal price;
	
	private CurrencyType currencyType;
	
	private BigDecimal damagePrice;
	
	private CarStatusType carStatusType;	

}
