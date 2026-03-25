package com.omwwmo.boardjwt.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.omwwmo.boardjwt.common.SignInResultDto;
import com.omwwmo.boardjwt.common.SignUpResultDto;
import com.omwwmo.boardjwt.service.SignService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/sign-api")
@RequiredArgsConstructor
public class SignController {
	private final SignService signService;
	
	@PostMapping("/sign-in")
	public SignInResultDto signIn(@RequestParam(required=true) String id
			, @RequestParam(required=true) String password) throws RuntimeException {
		SignInResultDto signInResultDto = signService.signin(id, password);
		
		return signInResultDto;
	}
	
	@PostMapping("/sign-up")
	public SignUpResultDto signUp(@RequestParam(required=true) String id
			, @RequestParam(required=true) String password
			, @RequestParam(required=true) String name
			, @RequestParam(required=true) String role) {
		SignUpResultDto signUpResultDto = signService.signup(id, password, name, role);
		
		return signUpResultDto;
	}
	
	@GetMapping("/exception")
	public void exceptionTest() throws RuntimeException {
		throw new RuntimeException("접근할 수 없습니다.");
	}
	
	@ExceptionHandler(value=RuntimeException.class)
	public Map<String, String> ExceptionHandler(RuntimeException e) {
		HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
		
		Map<String, String> map = new HashMap<>();
		map.put("error type", httpStatus.getReasonPhrase());
		map.put("code", "400");
		map.put("message", "에러 발생");
		
		return map;
	}
}
