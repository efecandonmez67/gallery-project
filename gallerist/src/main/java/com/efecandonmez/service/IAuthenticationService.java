package com.efecandonmez.service;

import com.efecandonmez.dto.AuthRequest;
import com.efecandonmez.dto.AuthResponse;
import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.RefreshTokenRequest;

public interface IAuthenticationService {
	
	public DtoUser register(AuthRequest input);
	
	public AuthResponse authenticate(AuthRequest input);
	
	public AuthResponse refreshToken(RefreshTokenRequest input);

}
