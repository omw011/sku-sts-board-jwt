package com.omwwmo.boardjwt.service;

import java.util.Collections;

//import org.slf4j.Logger;			// Logger 오류 찾기
//import org.slf4j.LoggerFactory;	// Logger 오류 찾기
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.omwwmo.boardjwt.common.CommonResponse;
import com.omwwmo.boardjwt.common.SignInResultDto;
import com.omwwmo.boardjwt.common.SignUpResultDto;
import com.omwwmo.boardjwt.domain.User;
import com.omwwmo.boardjwt.repository.UserRepository;
import com.omwwmo.boardjwt.security.JwtTokenProvider;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignService {
	private final UserRepository userRepository;
	private final JwtTokenProvider jwtTokenProvider;
	private final PasswordEncoder passwordEncoder;
	
//	private Logger logger = LoggerFactory.getLogger(SignService.class);	// Logger 오류 찾기
	
	public SignUpResultDto signup(String id, String password, String name, String role) {
		User user;
		if (role.equalsIgnoreCase("admin")) {
			user = User.builder().uid(id).name(name).password(passwordEncoder.encode(password))
					.roles(Collections.singletonList("ROLE_ADMIN")).build();
//			logger.info("SignService -> signup -> admin -> if");		// Logger 오류 찾기
		} else {
			user = User.builder().uid(id).name(name).password(passwordEncoder.encode(password))
					.roles(Collections.singletonList("ROLE_USER")).build();
		}
		
		User savedUser = userRepository.save(user);
		SignUpResultDto signUpResultDto = new SignUpResultDto();
		
		if (!savedUser.getName().isEmpty()) {
			setSuccessResult(signUpResultDto);
		} else {
			setFailResult(signUpResultDto);
		}
		return signUpResultDto;
	}
	
	private void setSuccessResult(SignUpResultDto result) {
		result.setSuccess(true);
		result.setCode(CommonResponse.SUCCESS.getCode());
		result.setMsg(CommonResponse.SUCCESS.getMsg());
	}
	
	private void setFailResult(SignUpResultDto result) {
		result.setSuccess(false);
		result.setCode(CommonResponse.FAIL.getCode());
		result.setMsg(CommonResponse.FAIL.getMsg());
	}
	
	public SignInResultDto signin(String id, String password) throws RuntimeException {
		User user = userRepository.getByUid(id);
		
		if (!passwordEncoder.matches(password, user.getPassword())) {
			throw new RuntimeException();
		}
		SignInResultDto signInResultDto = SignInResultDto.builder()
										.token(jwtTokenProvider.createToken(String.valueOf(user.getUid()), user.getRoles())).build();
										// null 일 경우, "null"로 치환
		setSuccessResult(signInResultDto);
		
		return signInResultDto;
	}
}
