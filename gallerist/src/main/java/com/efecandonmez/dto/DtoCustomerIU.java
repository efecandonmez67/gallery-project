package com.efecandonmez.dto;

import java.util.Date;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoCustomerIU {

	private Long id;

	@NotNull
	private String firstName;
	
	@NotNull
	private String lastName;

	@NotNull
	private String tckn;

	@NotNull
	private Date birthOfDate;

	@NotNull
	private Long addressId;

	@NotNull
	private Long accountId;
}
