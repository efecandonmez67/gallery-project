package com.efecandonmez.controller;

import com.efecandonmez.dto.AuthRequest;
import com.efecandonmez.dto.AuthResponse;
import com.efecandonmez.dto.DtoUser;
import com.efecandonmez.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {

	
	public RootEntity<DtoUser> register(AuthRequest input);
	
	public RootEntity<AuthResponse> authenticate(AuthRequest input);
	
	public RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);
}
