package com.vd.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vd.dto.AuthResponse;
import com.vd.dto.ChangePasswordRequest;
import com.vd.dto.LoginRequest;
import com.vd.dto.LogoutRequest;
import com.vd.dto.RefreshTokenRequest;
import com.vd.entity.RefreshTokenEntity;
import com.vd.entity.UserEntity;
import com.vd.repository.IUserRepository;
import com.vd.service.AuthService;
import com.vd.service.RefreshTokenService;
import com.vd.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	
	private final IUserRepository userRepository;

	private final JwtUtil jwtUtil;

	private final RefreshTokenService refreshTokenService;

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody LoginRequest request) {

		authService.register(request);

		return ResponseEntity.ok("User Registered");
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

		String accessToken = authService.login(request);

		RefreshTokenEntity refreshToken = refreshTokenService.createRefreshToken(request.getUsername());

		return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken.getToken()));
	}

	@PostMapping("/refresh")
	public ResponseEntity<AuthResponse> refreshToken(@RequestBody RefreshTokenRequest request) {

		RefreshTokenEntity refreshToken = refreshTokenService.verifyRefreshToken(request.getRefreshToken());
		UserEntity user = userRepository.findByUsername(
		                        refreshToken.getUsername()
		                )
		                .orElseThrow();

		String accessToken = jwtUtil.generateToken(user);
		
//		String accessToken = jwtUtil.generateToken(refreshToken.getUsername());

		return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken.getToken()));
	}

	
	@PostMapping("/logout")
	public ResponseEntity<String> logout(
			@RequestBody LogoutRequest request) {

	    refreshTokenService.logout(
	            request.getRefreshToken()
	    );

	    return ResponseEntity.ok(
	            "Logged Out Successfully"
	    );
	}
	
	
	@PostMapping("/change-password")
	public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequest request) {

		authService.changePassword(request);

		return ResponseEntity.ok("Password Changed Successfully");
	}
	
	@GetMapping("/test")
	public ResponseEntity<String> test() {

		return ResponseEntity.ok("Authenticated");
	}
}